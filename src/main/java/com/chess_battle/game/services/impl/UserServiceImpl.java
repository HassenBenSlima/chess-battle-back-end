package com.chess_battle.game.services.impl;

import com.chess_battle.game.entities.User;
import com.chess_battle.game.repositories.UserRepository;
import com.chess_battle.game.services.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public UserServiceImpl(UserRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public User register(User u) {
        u.setPassword(encoder.encode(u.getPassword()));
        return repo.save(u);
    }

    public User login(User u) {
        return repo.findByUsername(u.getUsername())
                .filter(x -> encoder.matches(u.getPassword(), x.getPassword()))
                .orElseThrow();
    }
}