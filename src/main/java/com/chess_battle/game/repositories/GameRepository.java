package com.chess_battle.game.repositories;

import com.chess_battle.game.entities.Game;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface GameRepository extends JpaRepository<Game, UUID> {
    List<Game> findByActiveTrue();

}