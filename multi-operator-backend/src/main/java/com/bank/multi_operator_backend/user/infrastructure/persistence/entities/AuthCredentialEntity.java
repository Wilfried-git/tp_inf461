package com.bank.multi_operator_backend.user.infrastructure.persistence.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_auth_credentials")
@IdClass(AuthCredentialId.class)
public class AuthCredentialEntity {
    @Id
    @Column(name = "user_id", length = 36, nullable = false)
    private String userId;

    @Id
    @Column(name = "method_code", length = 32, nullable = false)
    private String methodCode;

    @Column(name = "secret_payload", length = 8192, nullable = false)
    private String secretPayload;

    protected AuthCredentialEntity() {
    }

    public AuthCredentialEntity(String userId, String methodCode, String secretPayload) {
        this.userId = userId;
        this.methodCode = methodCode;
        this.secretPayload = secretPayload;
    }

    public String getUserId() {
        return userId;
    }

    public String getMethodCode() {
        return methodCode;
    }

    public String getSecretPayload() {
        return secretPayload;
    }
}