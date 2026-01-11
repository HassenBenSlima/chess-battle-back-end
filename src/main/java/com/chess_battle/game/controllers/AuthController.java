package com.chess_battle.game.controllers;

import com.chess_battle.game.entities.User;
import com.chess_battle.game.services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public User register(@RequestBody User u){
        return service.register(u);
    }

    @PostMapping("/login")
    public User login(@RequestBody User u){
        return service.login(u);
    }


    @GetMapping("/online")
    public List<User> online(){
        return service.onlineUsers();
    }
}