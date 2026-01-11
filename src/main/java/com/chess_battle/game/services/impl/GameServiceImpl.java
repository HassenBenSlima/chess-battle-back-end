package com.chess_battle.game.services.impl;

import com.chess_battle.game.entities.Game;
import com.chess_battle.game.entities.Move;
import com.chess_battle.game.repositories.GameRepository;
import com.chess_battle.game.repositories.MoveRepository;
import com.chess_battle.game.services.GameService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class GameServiceImpl implements GameService {


    private final GameRepository gameRepository;
    private final MoveRepository moveRepository;

    public GameServiceImpl(GameRepository gameRepository, MoveRepository moveRepository) {
        this.gameRepository = gameRepository;
        this.moveRepository = moveRepository;
    }

    public Game createGame(String from, String to) {
        Game game = new Game();
        game.setWhitePlayer(from);
        game.setBlackPlayer(to);
        return gameRepository.save(game);
    }

    public Game createGame(String whitePlayer, String blackPlayer, String player1, String player2) {
        Game game = new Game();
        game.setWhitePlayer(whitePlayer);
        game.setBlackPlayer(blackPlayer);
        game.setCurrentPlayer("white"); // White always starts
        game.setStatus("ACTIVE");
        game.setCreatedAt(LocalDateTime.now());

        // Save to database
        return gameRepository.save(game);
    }

    public String getNextPlayer(UUID gameId) {
//        Game game = gameRepository.findById(gameId).orElseThrow();
        List<Move> moves = moveRepository.findByGameIdOrderByTimeAsc(gameId);

        // If no moves yet, it's white's turn
        if (moves.isEmpty()) {
            return "white";
        }

        // Alternate turns: even moves = white, odd moves = black
        return moves.size() % 2 == 0 ? "white" : "black";
    }

    public List<Game> activeGames() {
        return gameRepository.findByActiveTrue();
    }
}