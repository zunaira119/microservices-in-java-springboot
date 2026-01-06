package com.project.authservice.entity;

import jakarta.persistence.*;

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

    public void setName(String name) {
        this.name = RoleType.valueOf(name);
    }
    public RoleType getName() {
        return this.name;
    }
}
