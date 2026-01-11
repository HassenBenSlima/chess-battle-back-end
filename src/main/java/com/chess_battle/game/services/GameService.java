package com.chess_battle.game.services;

import com.chess_battle.game.entities.Game;

public interface GameService {

    Game createGame(String from, String to);
}
