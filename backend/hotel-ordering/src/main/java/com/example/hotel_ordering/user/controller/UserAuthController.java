package com.example.hotel_ordering.user.controller;

import com.example.hotel_ordering.auth.dto.AuthRequest;
import com.example.hotel_ordering.auth.dto.AuthResponse;
import com.example.hotel_ordering.auth.dto.RegisterRequest;
import com.example.hotel_ordering.user.service.UserAuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user/auth")
public class UserAuthController {

    private final UserAuthService userAuthService;

    public UserAuthController(UserAuthService userAuthService) {
        this.userAuthService = userAuthService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return userAuthService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthRequest request) {
        return userAuthService.login(request);
    }
}
