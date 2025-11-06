package com.example.AuthApp.service;

// package com.example.authapp.service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.AuthApp.model.User;
import com.example.AuthApp.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder;

    public UserService(UserRepository repo, BCryptPasswordEncoder encoder){
        this.repo=repo; this.encoder=encoder;
    }

    public User register(String username, String email, String rawPassword) {
        if (repo.existsByEmail(email) || repo.existsByUsername(username)) {
            throw new RuntimeException("User exists");
        }
        
        String hashed = encoder.encode(rawPassword);
        User u = new User(username, email, hashed);
        return repo.save(u);
    }

    public User findByEmail(String email){ return repo.findByEmail(email).orElseThrow(() -> new RuntimeException("Not found")); }
    public User findByUsername(String username){ return repo.findByUsername(username).orElseThrow(() -> new RuntimeException("Not found")); }
}
