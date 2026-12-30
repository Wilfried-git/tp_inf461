package com.bank.multi_operator_backend.user.infrastructure.persistence.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_auth_preferences")
public class UserPreferenceEntity {
    @Id
    @Column(name = "user_id", length = 36, nullable = false)
    private String userId;

    @Column(name = "auth_method_code", length = 32, nullable = false)
    private String authMethodCode;

    protected UserPreferenceEntity() {
    }

    public UserPreferenceEntity(String userId, String authMethodCode) {
        this.userId = userId;
        this.authMethodCode = authMethodCode;
    }

    public String getUserId() {
        return userId;
    }

    public String getAuthMethodCode() {
        return authMethodCode;
    }
}