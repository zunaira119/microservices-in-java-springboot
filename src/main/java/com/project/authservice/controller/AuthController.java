package com.project.authservice.controller;

import com.project.authservice.dto.AuthResponse;
import com.project.authservice.dto.LoginRequest;
import com.project.authservice.dto.RefreshRequest;
import com.project.authservice.dto.RegisterRequest;
import com.project.authservice.config.JwtService;
import com.project.authservice.entity.RefreshToken;
import com.project.authservice.service.EmailVerificationService;
import com.project.authservice.service.RefreshTokenService;
import com.project.authservice.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Auth API")
@SecurityRequirement(name = "bearerAuth")
public class AuthController {

    private final UserService userService;
    private final RefreshTokenService refreshTokenService;
    private final JwtService jwtService;
    private final EmailVerificationService emailVerificationService;

    public AuthController(UserService userService, RefreshTokenService refreshTokenService, JwtService jwtService, EmailVerificationService emailVerificationService) {
        this.userService = userService;
        this.refreshTokenService = refreshTokenService;
        this.jwtService = jwtService;
        this.emailVerificationService = emailVerificationService;
    }

    @PostMapping("/register")
    @Operation(summary = "Register a new user")
    public String register(@Valid @RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    @Operation(summary = "Login and receive JWT + Refresh Token")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }
    @PostMapping("/refresh")
    public AuthResponse refresh(@RequestBody RefreshRequest request) {
        RefreshToken token = refreshTokenService.verify(request.refreshToken());
        String newAccessToken = jwtService.generateToken(token.getUser());
        return new AuthResponse(newAccessToken, request.refreshToken());
    }

    @GetMapping("/verify")
    public ResponseEntity<String> verify(@RequestParam String token) {
        emailVerificationService.verify(token);
        return ResponseEntity.ok("Email verified successfully");
    }
}
