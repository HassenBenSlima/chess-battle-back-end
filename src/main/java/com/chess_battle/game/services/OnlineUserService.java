package com.chess_battle.game.services;

import java.util.Set;

public interface OnlineUserService {

    void add(String username);

    void remove(String username);

    Set<String> getOnlineUsers();

    Set<String> getAll();
}
