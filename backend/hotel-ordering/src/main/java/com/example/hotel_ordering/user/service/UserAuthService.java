package com.example.hotel_ordering.user.service;

import com.example.hotel_ordering.auth.AuthService;
import com.example.hotel_ordering.auth.dto.AuthRequest;
import com.example.hotel_ordering.auth.dto.AuthResponse;
import com.example.hotel_ordering.auth.dto.RegisterRequest;
import org.springframework.stereotype.Service;

import static com.example.hotel_ordering.auth.AuthService.USER_ROLE;

@Service
public class UserAuthService {

    private final AuthService authService;

    public UserAuthService(AuthService authService) {
        this.authService = authService;
    }

    public AuthResponse register(RegisterRequest request) {
        return authService.register(request.withRole(USER_ROLE));
    }

    public AuthResponse login(AuthRequest request) {
        return authService.loginForRole(request, USER_ROLE);
    }
}
