package com.example.hotel_ordering.admin.service;

import com.example.hotel_ordering.auth.AuthService;
import com.example.hotel_ordering.auth.dto.AuthRequest;
import com.example.hotel_ordering.auth.dto.AuthResponse;
import org.springframework.stereotype.Service;

import static com.example.hotel_ordering.auth.AuthService.ADMIN_ROLE;

@Service
public class AdminAuthService {

    private final AuthService authService;

    public AdminAuthService(AuthService authService) {
        this.authService = authService;
    }

    public AuthResponse login(AuthRequest request) {
        return authService.loginForRole(request, ADMIN_ROLE);
    }
}
