package com.chess_battle.game.controllers;

import com.chess_battle.game.entities.Game;
import com.chess_battle.game.entities.Invitation;
import com.chess_battle.game.entities.Move;
import com.chess_battle.game.services.GameService;
import com.chess_battle.game.services.MoveService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.UUID;

@Controller
public class GameSocketController {
    private final GameService gameService;
    private final SimpMessagingTemplate messaging;
    private final MoveService moveService;

    public GameSocketController(GameService gameService, SimpMessagingTemplate messaging, MoveService moveService) {
        this.gameService = gameService;
        this.messaging = messaging;
        this.moveService = moveService;
    }

    // Invitations
    @MessageMapping("/invite")
    @SendTo("/topic/invitations")
    public Invitation sendInvite(Invitation invitation) {
        return invitation;
    }

    // Accept invitation → create game
    @MessageMapping("/accept")
    public void acceptInvite(@Payload Invitation invitation) {
        // Randomly assign who plays white and who plays black
        boolean fromPlaysWhite = Math.random() > 0.5;

//        String whitePlayer = fromPlaysWhite ? invitation.getFrom() : invitation.getTo();
//        String blackPlayer = fromPlaysWhite ? invitation.getTo() : invitation.getFrom();

        // Create game with proper player assignment
        Game game = gameService.createGame(
                invitation.getFrom(),
                invitation.getTo()
        );

        // Send game info to both players
        messaging.convertAndSend("/topic/game-created/" + invitation.getFrom(), game);
        messaging.convertAndSend("/topic/game-created/" + invitation.getTo(), game);
    }

    // Make a move
    @MessageMapping("/move/{gameId}")
    public void makeMove(@DestinationVariable UUID gameId, @Payload Move move) {
        // Save the move
        moveService.saveMove(gameId, move.getFromPos(), move.getToPos());

        // Get all moves for this game
        List<Move> moves = moveService.getMoves(gameId);

        // Determine whose turn it is next
        String nextPlayer = gameService.getNextPlayer(gameId);

        // Create response object
        GameMoveResponse response = new GameMoveResponse(moves, nextPlayer);

        // Send to both players
        messaging.convertAndSend("/topic/game/" + gameId, response);
    }
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    // Helper class for move response
    public static class GameMoveResponse {
        private List<Move> moves;
        private String nextPlayer;

    }
}