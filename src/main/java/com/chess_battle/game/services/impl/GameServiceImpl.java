package com.chess_battle.game.services.impl;

import com.chess_battle.game.entities.Game;
import com.chess_battle.game.repositories.GameRepository;
import com.chess_battle.game.services.GameService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameServiceImpl implements GameService {


    private final GameRepository gameRepository;

    public GameServiceImpl(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public Game createGame(String from, String to) {
        Game game = new Game();
        game.setWhitePlayer(from);
        game.setBlackPlayer(to);
        return gameRepository.save(game);
    }

    public List<Game> activeGames() {
        return gameRepository.findByActiveTrue();
    }
}