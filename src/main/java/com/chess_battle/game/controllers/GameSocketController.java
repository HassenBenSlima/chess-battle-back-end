package com.chess_battle.game.controllers;

import com.chess_battle.game.entities.Game;
import com.chess_battle.game.entities.Invitation;
import com.chess_battle.game.entities.Move;
import com.chess_battle.game.services.GameService;
import com.chess_battle.game.services.MoveService;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class GameSocketController {


    private final GameService gameService;
    private final SimpMessagingTemplate messaging;   // 👈 ADD THIS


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
    @SendTo("/topic/games")
    public void acceptInvite(Invitation invitation) {
        Game g = gameService.createGame(invitation.getFrom(), invitation.getTo());
        messaging.convertAndSend("/topic/game-created/" + invitation.getFrom(), g);
        messaging.convertAndSend("/topic/game-created/" + invitation.getTo(), g);
    }

    // Make a move
    @MessageMapping("/move/{gameId}")
    @SendTo("/topic/game/{gameId}")
    public void makeMove(@DestinationVariable Long gameId, @Payload Move move) {
        moveService.saveMove(gameId, move.getFromPos(), move.getToPos());
        moveService.getMoves(gameId);
        messaging.convertAndSend("/topic/game/" + gameId,
                moveService.getMoves(gameId));
    }
}