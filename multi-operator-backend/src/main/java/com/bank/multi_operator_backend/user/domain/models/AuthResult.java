package com.bank.multi_operator_backend.user.domain.models;

public record AuthResult(boolean success, String methodUsed, String token, String errorMessage) {
    public static AuthResult success(String methodUsed) {
        return new AuthResult(true, methodUsed, null, null);
    }

    public static AuthResult failure(String methodUsed, String errorMessage) {
        return new AuthResult(false, methodUsed, null, errorMessage);
    }
}