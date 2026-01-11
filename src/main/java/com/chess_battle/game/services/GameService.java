package com.chess_battle.game.services;

import com.chess_battle.game.entities.Game;

import java.util.UUID;

public interface GameService {

    Game createGame(String from, String to);

    String getNextPlayer(UUID gameId);
}
