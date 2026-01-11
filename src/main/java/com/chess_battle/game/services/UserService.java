package com.chess_battle.game.services;

import com.chess_battle.game.entities.User;

import java.util.List;

public interface UserService {

    User register(User u);

    User login(User u);

    List<User> onlineUsers();
}
