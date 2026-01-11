package com.chess_battle.game.repositories;

import com.chess_battle.game.entities.Move;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MoveRepository extends JpaRepository<Move, UUID> {}
