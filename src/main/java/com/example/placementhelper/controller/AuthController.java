package com.example.placementhelper.controller;

import com.example.placementhelper.dto.AuthResponse;
import com.example.placementhelper.dto.LoginRequest;
import com.example.placementhelper.dto.RegisterRequest;
import com.example.placementhelper.dto.UserDto;
import com.example.placementhelper.service.AuthService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;

    // Manual constructor for dependency injection
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public UserDto register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return authService.login(request.getEmail(), request.getPassword());
    }
}
