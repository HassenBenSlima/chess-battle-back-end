package com.chess_battle.game.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Move {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private Long gameId;

    private String fromPos;
    private String toPos;

    private LocalDateTime time;

    @PrePersist
    public void prePersist() {
        if (time == null) time = LocalDateTime.now();
    }
}