package com.chess_battle.game.controllers;

import com.chess_battle.game.entities.Invitation;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class GameSocketController {

    @MessageMapping("/invite")
    @SendTo("/topic/invitations")
    public Invitation sendInvite(Invitation invitation) {

        return invitation;
    }
}