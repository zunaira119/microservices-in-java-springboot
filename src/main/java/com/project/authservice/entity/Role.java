package com.project.authservice.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.Id;

@Entity
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private RoleType name;

    public enum RoleType {
        USER,
        ADMIN
    }
}
