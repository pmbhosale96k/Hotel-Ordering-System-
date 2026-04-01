package com.example.hotel_ordering.auth;

import com.example.hotel_ordering.common.entity.User;
import com.example.hotel_ordering.common.repository.UserRepository;
import com.example.hotel_ordering.config.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    // 🔐 Register
    @PostMapping("/register")
    public String register(@RequestBody User user) {

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);

        return "User registered";
    }

    // 🔐 Login
    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User dbUser = userRepository.findByEmail(user.getEmail())
                .orElseThrow();

        if (!passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {
            return "Invalid credentials ❌";
        }

        return jwtService.generateToken(dbUser.getEmail(), dbUser.getRole());
    }
}