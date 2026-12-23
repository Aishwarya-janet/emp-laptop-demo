package com.example.emplaptoptdemo.controller;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.example.emplaptoptdemo.model.UserEntity;
import com.example.emplaptoptdemo.repo.UserRepo;

@RestController
public class AuthController{

    private final UserRepo repo;
    private final PasswordEncoder encoder;

    public AuthController(UserRepo repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    @PostMapping("/register")
    public String register(@RequestBody UserEntity user) {
        user.setPassword(encoder.encode(user.getPassword()));
        repo.save(user);
        return "User registered successfully!";
    }

    @GetMapping("/public")
    public String publicApi() {
        return "Hi, I am a public API";
    }

    @GetMapping("/user")
    public String userApi() {
        return "Welcome to User API";
    }

    @GetMapping("/admin")
    public String adminApi() {
        return "Welcome to Admin API";
    }
}