package com.project.authservice.service;

import com.project.authservice.entity.User;
import com.project.authservice.entity.VerificationToken;
import com.project.authservice.repository.UserRepository;
import com.project.authservice.repository.VerificationTokenRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
public class EmailVerificationService {

    private final VerificationTokenRepository repo;
    private final UserRepository userRepository;

    public EmailVerificationService(VerificationTokenRepository repo,
                                    UserRepository userRepository) {
        this.repo = repo;
        this.userRepository = userRepository;
    }

    public String createToken(User user) {
        VerificationToken token = new VerificationToken();
        token.setUser(user);
        token.setToken(UUID.randomUUID().toString());
        token.setExpiryDate(Instant.now().plus(24, ChronoUnit.HOURS));

        repo.save(token);
        return token.getToken();
    }

    public void verify(String tokenValue) {
        VerificationToken token = repo.findByToken(tokenValue)
                .orElseThrow(() -> new RuntimeException("Invalid token"));

        if (token.getExpiryDate().isBefore(Instant.now())) {
            throw new RuntimeException("Token expired");
        }

        User user = token.getUser();
        user.setEnabled(true);
        userRepository.save(user);
        repo.delete(token);
    }

    public void sendVerificationEmail(String email, String token) {
    }
}

