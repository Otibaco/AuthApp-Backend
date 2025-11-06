package com.example.AuthApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/welcome")
    public String Welcome(){
        return "Welcome you have bypassed the Spring Auth";
        
    }
    
}
