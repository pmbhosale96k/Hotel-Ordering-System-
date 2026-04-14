package com.example.hotel_ordering.config.security;

import com.example.hotel_ordering.common.entity.User;
import com.example.hotel_ordering.common.repository.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        String normalizedRole = user.getRole()
                .replace("ROLE_", "")
                .trim()
                .toUpperCase(Locale.ROOT);

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(normalizedRole)
                .build();
    }
}
