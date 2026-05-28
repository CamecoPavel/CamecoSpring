package com.example.rentalservice.service;

import com.example.rentalservice.model.RefreshToken;
import com.example.rentalservice.model.User;
import com.example.rentalservice.repository.RefreshTokenRepository;
import com.example.rentalservice.repository.UserRepository;
import com.example.rentalservice.security.JwtUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final RefreshTokenRepository refreshTokenRepository;

    public Map<String, String> register(String username, String password, String email) {

        if (userRepository.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        User user = User.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .email(email)
                .role("ROLE_USER")
                .build();

        userRepository.save(user);

        return Map.of("message", "registered");
    }

    public Map<String, String> login(String username, String password) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        String accessToken = jwtUtil.generateAccessToken(username, user.getRole());
        String refreshToken = jwtUtil.generateRefreshToken(username);

        RefreshToken rt = new RefreshToken();
        rt.setToken(refreshToken);
        rt.setUser(user);
        rt.setExpiryDate(LocalDateTime.now().plusDays(1));

        refreshTokenRepository.save(rt);

        return Map.of(
                "accessToken", accessToken,
                "refreshToken", refreshToken
        );
    }

    @Transactional
    public Map<String, String> refresh(String refreshToken) {

        RefreshToken token = refreshTokenRepository.findByToken(refreshToken)
                .orElseThrow(() -> new RuntimeException("Invalid refresh token"));

        if (token.getExpiryDate().isBefore(LocalDateTime.now())) {
            refreshTokenRepository.delete(token);
            throw new RuntimeException("Refresh token expired");
        }

        User user = token.getUser();

        String newAccessToken = jwtUtil.generateAccessToken(
                user.getUsername(),
                user.getRole()
        );

        return Map.of("accessToken", newAccessToken);
    }

    public Map<String, String> logout(String refreshToken) {

        refreshTokenRepository.deleteByToken(refreshToken);

        return Map.of("message", "logged out");
    }
}