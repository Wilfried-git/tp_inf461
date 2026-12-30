package com.bank.multi_operator_backend.user.methods;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.bank.multi_operator_backend.user.domain.AuthMethod;
import com.bank.multi_operator_backend.user.domain.models.AuthCredentials;
import com.bank.multi_operator_backend.user.domain.models.AuthResult;

public class RecordingPasswordAuth implements AuthMethod {
    private final Map<String, AuthCredentials> credentialsByUser = new ConcurrentHashMap<>();

    @Override
    public String getCode() {
        return "PASSWORD";
    }

    @Override
    public void enroll(String userId, AuthCredentials credentials) {
        credentialsByUser.put(userId, credentials);
    }

    @Override
    public AuthResult authenticate(String userId, AuthCredentials credentials) {
        return credentials != null && credentials.equals(credentialsByUser.get(userId))
                ? AuthResult.success(getCode())
                : AuthResult.failure(getCode(), "Identifiants invalides");
    }
}
