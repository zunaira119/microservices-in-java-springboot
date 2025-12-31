package com.project.authservice.dto;

import jakarta.validation.constraints.NotBlank;

public class RegisterRequest {

    @NotBlank
    public String username;

    @NotBlank
    public String password;

    @NotBlank
    public String email;
}
