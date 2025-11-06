package com.example.AuthApp.controller;
import java.util.Map;

import org.springframework.http.ResponseEntity;
// package com.example.authapp.controller;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.example.AuthApp.model.User;
import com.example.AuthApp.service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {
    private final UserService userService;
    
    public UserController(UserService userService){ this.userService=userService; }

    @GetMapping("/me")
    public ResponseEntity<?> me(Authentication authentication){
        // authentication.getPrincipal() is username (we set it in filter)
        String username = (String) authentication.getPrincipal();
        User user = userService.findByUsername(username);
        return ResponseEntity.ok(Map.of("username", user.getUsername(), "email", user.getEmail()));
    }
}