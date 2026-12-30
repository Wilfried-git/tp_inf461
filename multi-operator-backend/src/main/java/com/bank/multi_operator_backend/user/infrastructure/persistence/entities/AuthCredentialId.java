package com.bank.multi_operator_backend.user.infrastructure.persistence.entities;

import java.io.Serializable;
import java.util.Objects;

public class AuthCredentialId implements Serializable {
    private String userId;
    private String methodCode;

    public AuthCredentialId() {
    }

    public AuthCredentialId(String userId, String methodCode) {
        this.userId = userId;
        this.methodCode = methodCode;
    }

    public String getUserId() {
        return userId;
    }

    public String getMethodCode() {
        return methodCode;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthCredentialId that)) {
            return false;
        }
        return Objects.equals(userId, that.userId)
                && Objects.equals(methodCode, that.methodCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userId, methodCode);
    }
}