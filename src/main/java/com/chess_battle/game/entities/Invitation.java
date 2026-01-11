package com.chess_battle.game.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Invitation {
    private String from;
    private String to;
    private String type; // "invite", "accept", "refuse"
}