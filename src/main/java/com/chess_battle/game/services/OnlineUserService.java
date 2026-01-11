package com.chess_battle.game.services;

import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OnlineUserService {

    private final Set<String> onlineUsers = ConcurrentHashMap.newKeySet();

    public void add(String username){
        if (username != null && !username.trim().isEmpty()) {
            onlineUsers.add(username);
        }
    }

    public void remove(String username) {
        // Add null check before removing
        if (username != null) {
            onlineUsers.remove(username);
        }
    }

    public Set<String> getOnlineUsers() {
        return Set.copyOf(onlineUsers);
    }



    public Set<String> getAll(){
        return onlineUsers;
    }
}
