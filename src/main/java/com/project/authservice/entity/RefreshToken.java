package com.project.authservice.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;

import java.time.Instant;

@Entity
public class RefreshToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String token;

    private Instant expiryDate;

    @OneToOne
    private User user;

    public void setUser(User user) {
    }

    public void setToken(String string) {
    }

    public void setExpiryDate(Instant plus) {
    }
}
