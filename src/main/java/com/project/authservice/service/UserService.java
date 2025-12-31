package com.project.authservice.service;

import com.project.authservice.config.JwtService;
import com.project.authservice.dto.LoginRequest;
import com.project.authservice.dto.RegisterRequest;
import com.project.authservice.entity.User;
import com.project.authservice.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenService refreshService;
    private final EmailService emailService;
    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String register(RegisterRequest request) {
        User user = new User();
        user.setUsername(request.username);
        user.setEmail(request.email);
        user.setPassword(encoder.encode(request.password));
        userRepo.save(user);

        String token = UUID.randomUUID().toString();
        emailService.sendVerificationEmail(user.getEmail(), token);

        return "Check email to verify account";
    }

    public String login(LoginRequest request) {
        User user = userRepo.findByUsername(request.username)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));

        if (!encoder.matches(request.password, user.getPassword()))
            throw new RuntimeException("Invalid credentials");

        return new AuthResponse(
                jwtService.generateToken(user),
                refreshService.create(user).getToken()
        );
    }
}
