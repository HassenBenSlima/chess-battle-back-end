package com.chess_battle.game.services;

import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OnlineUserService {

    private final Set<String> onlineUsers = ConcurrentHashMap.newKeySet();

    public void add(String username){
        onlineUsers.add(username);
    }

    public void remove(String username){
        onlineUsers.remove(username);
    }

    public Set<String> getAll(){
        return onlineUsers;
    }
}
