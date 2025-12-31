package com.project.authservice.controller;

import com.project.authservice.dto.LoginRequest;
import com.project.authservice.dto.RegisterRequest;
import com.project.authservice.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Auth API")
@SecurityRequirement(name = "bearerAuth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    @Operation(summary = "Register a new user")
    public String register(@Valid @RequestBody RegisterRequest request) {
        return userService.register(request);
    }

    @PostMapping("/login")
    @Operation(summary = "Login and receive JWT + Refresh Token")
    public String login(@RequestBody LoginRequest request) {
        return userService.login(request);
    }
}
