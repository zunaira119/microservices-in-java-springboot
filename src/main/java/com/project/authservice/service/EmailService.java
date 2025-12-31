package com.project.authservice.service;

import org.springframework.stereotype.Service;

@Service
public class EmailService {

    public void sendVerificationEmail(String email, String token) {
        System.out.println("Verify account: http://localhost:8081/api/auth/verify?token=" + token);
    }
}
