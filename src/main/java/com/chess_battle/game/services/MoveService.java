package com.chess_battle.game.services;

import com.chess_battle.game.entities.Move;

import java.util.List;
import java.util.UUID;

public interface MoveService {

    Move saveMove(UUID gameId, String fromPos, String toPos);
    List<Move> getMoves(UUID gameId);

}
