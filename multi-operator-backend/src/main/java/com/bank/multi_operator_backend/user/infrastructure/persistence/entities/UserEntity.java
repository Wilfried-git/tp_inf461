package com.bank.multi_operator_backend.user.infrastructure.persistence.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @Column(name = "user_id", length = 36, nullable = false)
    private String userId;

    @Column(name = "role", length = 16, nullable = false)
    private String role;

    protected UserEntity() {
    }

    public UserEntity(String userId, String role) {
        this.userId = userId;
        this.role = role;
    }

    public String getUserId() {
        return userId;
    }

    public String getRole() {
        return role;
    }
}