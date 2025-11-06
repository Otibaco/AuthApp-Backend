package com.example.AuthApp.controller;

import com.example.AuthApp.model.User; // ✅ FIXED: import your own model, not org.apache.catalina.User
import com.example.AuthApp.dto.AuthRequest;
import com.example.AuthApp.dto.AuthResponse;
import com.example.AuthApp.dto.SignupRequest;
import com.example.AuthApp.security.JwtUtils;
import com.example.AuthApp.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final BCryptPasswordEncoder encoder;
    private final JwtUtils jwtUtils;

    public AuthController(UserService userService, BCryptPasswordEncoder encoder, JwtUtils jwtUtils) {
        this.userService = userService;
        this.encoder = encoder;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest req) {
        try {
            User user = userService.register(req.username(), req.email(), req.password());
            return ResponseEntity.ok("User created successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        try {
            User user = userService.findByEmail(req.email());
            if (!encoder.matches(req.password(), user.getPassword())) {
                return ResponseEntity.status(401).body("Invalid credentials");
            }
            String token = jwtUtils.generateToken(user.getUsername());
            return ResponseEntity.ok(new AuthResponse(token));
            
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }
}
