package com.chess_battle.game.services.impl;

import com.chess_battle.game.entities.Move;
import com.chess_battle.game.repositories.MoveRepository;
import com.chess_battle.game.services.MoveService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class MoveServiceImpl implements MoveService {

     private final MoveRepository moveRepository;

    public MoveServiceImpl(MoveRepository moveRepository) {
        this.moveRepository = moveRepository;
    }

    public Move saveMove(UUID gameId, String fromPos, String toPos) {
        Move move = Move.builder()
                .gameId(gameId)
                .fromPos(fromPos)
                .toPos(toPos)
                .build();
        return moveRepository.save(move);
    }

    @Override
    public List<Move> getMoves(UUID gameId) {
        return moveRepository.findByGameIdOrderByTimeAsc(gameId);

    }
}
