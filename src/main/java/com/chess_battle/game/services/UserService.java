package com.chess_battle.game.services;

import com.chess_battle.game.entities.User;

public interface UserService {

    User register(User u);

    User login(User u);
}
