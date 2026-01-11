package com.chess_battle.game.services;

import com.chess_battle.game.entities.Move;

import java.util.List;

public interface MoveService {

    Move saveMove(Long gameId, String fromPos, String toPos);
    List<Move> getMoves(Long gameId);

}
