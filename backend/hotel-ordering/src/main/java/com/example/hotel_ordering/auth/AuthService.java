package com.example.hotel_ordering.auth;

import com.example.hotel_ordering.auth.dto.AuthRequest;
import com.example.hotel_ordering.auth.dto.AuthResponse;
import com.example.hotel_ordering.auth.dto.RegisterRequest;
import com.example.hotel_ordering.auth.exception.AuthException;
import com.example.hotel_ordering.common.entity.User;
import com.example.hotel_ordering.common.repository.UserRepository;
import com.example.hotel_ordering.config.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    public static final String USER_ROLE = "USER";
    public static final String ADMIN_ROLE = "ADMIN";

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest request) {
        String normalizedEmail = normalizeEmail(request.email());

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new AuthException("Email is already registered", HttpStatus.CONFLICT);
        }

        String role = normalizeRole(request.role());
        User user = User.builder()
                .name(request.name().trim())
                .email(normalizedEmail)
                .password(passwordEncoder.encode(request.password()))
                .role(role)
                .build();

        userRepository.save(user);

        return new AuthResponse(
                "User registered successfully",
                jwtService.generateToken(user.getEmail(), user.getRole()));
    }

    public AuthResponse login(AuthRequest request) {
        return authenticate(request, null);
    }

    public AuthResponse loginForRole(AuthRequest request, String expectedRole) {
        return authenticate(request, normalizeRole(expectedRole));
    }

    private AuthResponse authenticate(AuthRequest request, String expectedRole) {
        String normalizedEmail = normalizeEmail(request.email());

        User dbUser = userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> new AuthException("No account found for this email", HttpStatus.NOT_FOUND));

        if (!passwordEncoder.matches(request.password(), dbUser.getPassword())) {
            throw new AuthException("Invalid email or password", HttpStatus.UNAUTHORIZED);
        }

        if (expectedRole != null && !expectedRole.equals(normalizeRole(dbUser.getRole()))) {
            throw new AuthException("You are not allowed to log in from this portal", HttpStatus.FORBIDDEN);
        }

        return new AuthResponse(
                "Login successful",
                jwtService.generateToken(dbUser.getEmail(), normalizeRole(dbUser.getRole())));
    }

    private String normalizeEmail(String email) {
        return email == null ? null : email.trim().toLowerCase();
    }

    private String normalizeRole(String role) {
        if (role == null || role.isBlank()) {
            return USER_ROLE;
        }

        String normalizedRole = role.trim().toUpperCase();
        if (!USER_ROLE.equals(normalizedRole) && !ADMIN_ROLE.equals(normalizedRole)) {
            throw new AuthException("Unsupported role: " + role, HttpStatus.BAD_REQUEST);
        }
        return normalizedRole;
    }
}
