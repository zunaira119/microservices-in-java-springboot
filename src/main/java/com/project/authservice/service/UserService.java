package com.project.authservice.service;

import com.project.authservice.config.JwtService;
import com.project.authservice.dto.AuthResponse;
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
    private final EmailVerificationService emailService;
    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder, JwtService jwtService, RefreshTokenService refreshService, EmailVerificationService emailService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.refreshService = refreshService;
        this.emailService = emailService;
    }

    public String register(RegisterRequest request) {
        if (userRepository.findByEmail(request.email).isPresent()) {
            throw new RuntimeException("User already exists");
        }
        User user = new User();
        user.setUsername(request.username);
        user.setEmail(request.email);
        user.setPassword(passwordEncoder.encode(request.password));
        userRepository.save(user);

        String token = emailService.createToken(user);
        System.out.println("Verify email: http://localhost:8080/api/auth/verify?token=" + token);

        return "Check email to verify account";
    }

    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByUsername(request.username)
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
        if (!user.isEnabled()) {
            throw new RuntimeException("Email not verified");
        }
        if (!passwordEncoder.matches(request.password, user.getPassword()))
            throw new RuntimeException("Invalid credentials");

        return new AuthResponse(
                jwtService.generateToken(user),
                refreshService.create(user).getToken()
        );
    }
}
