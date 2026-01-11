package com.chess_battle.game.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "user_data")   // <- plus correct que name dans @Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true)
    private String username;
    private String password;
    private Boolean online;

    @PrePersist
    public void prePersist() {
        if (online == null) online = Boolean.FALSE;
    }

}