package com.bank.multi_operator_backend.user.domain;

import java.util.UUID;

import com.bank.multi_operator_backend.user.domain.models.AuthCredentials;
import com.bank.multi_operator_backend.user.domain.models.AuthResult;

public class User {
    private final String id;
    private final Role role;

    private User(String id, Role role) {
        this.id = id;
        this.role = role;
    }

    public static User createClient() {
        return new User(UUID.randomUUID().toString(), Role.CLIENT);
    }

    public static User createAdmin() {
        return new User(UUID.randomUUID().toString(), Role.ADMIN);
    }

    public static User restore(String id, String role) {
        return new User(id, Role.valueOf(role));
    }

    public String enrollDefault(AuthCredentials credentials) {
        AuthMethod method = AuthMethodRegister.getInstance().getDefaultMethod();
        method.enroll(id, credentials);
        return method.getCode();
    }

    public AuthResult authenticate(String methodCode, AuthCredentials credentials) {
        AuthMethod method = AuthMethodRegister.getInstance().getMethod(methodCode);
        return method.authenticate(id, credentials);
    }

    public String getId() {
        return id;
    }

    public String getRole() {
        return role.name();
    }

    private enum Role {
        CLIENT,
        ADMIN
    }
}