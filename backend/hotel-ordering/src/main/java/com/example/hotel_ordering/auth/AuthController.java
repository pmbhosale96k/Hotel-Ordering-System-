package com.example.hotel_ordering.auth;

import com.example.hotel_ordering.auth.dto.AuthRequest;
import com.example.hotel_ordering.auth.dto.AuthResponse;
import com.example.hotel_ordering.auth.dto.RegisterRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import static com.example.hotel_ordering.auth.AuthService.USER_ROLE;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request.withRole(USER_ROLE));
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody AuthRequest request) {
        return authService.login(request);
    }
}
