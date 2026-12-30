package com.bank.multi_operator_backend.user.domain;

import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

import com.bank.multi_operator_backend.shared.messages.UserMessages;

public class AuthMethodRegister {
    private static volatile AuthMethodRegister instance;

    private final Map<String, AuthMethod> methods = new ConcurrentHashMap<>();
    private volatile AuthMethod defaultMethod;

    private AuthMethodRegister(Collection<AuthMethod> methods, AuthMethod defaultMethod) {
        this.defaultMethod = Objects.requireNonNull(defaultMethod, "defaultMethod must not be null");
        register(defaultMethod);
        registerAll(methods);
    }

    public static synchronized AuthMethodRegister initialize(Collection<AuthMethod> methods, AuthMethod defaultMethod) {
        AuthMethodRegister configured = new AuthMethodRegister(methods, defaultMethod);
        if (instance == null) {
            instance = configured;
        } else {
            instance.methods.clear();
            instance.methods.putAll(configured.methods);
            instance.defaultMethod = configured.defaultMethod;
        }
        return instance;
    }

    public static AuthMethodRegister getInstance() {
        AuthMethodRegister current = instance;
        if (current == null) {
            throw new IllegalStateException("AuthMethodRegister must be initialized with a default method");
        }
        return current;
    }

    public AuthMethod getDefaultMethod() {
        return defaultMethod;
    }

    public void register(AuthMethod method) {
        String code = normalize(method.getCode());
        AuthMethod previous = methods.putIfAbsent(code, method);
        if (previous != null && previous != method) {
            throw new IllegalArgumentException(UserMessages.authMethodAlreadyRegistered(code));
        }
    }

    public void registerAll(Collection<AuthMethod> methodsToRegister) {
        methodsToRegister.forEach(this::register);
    }

    public AuthMethod getMethod(String code) {
        AuthMethod method = methods.get(normalize(code));
        if (method == null) {
            throw new IllegalArgumentException(UserMessages.authMethodNotRegistered(code));
        }
        return method;
    }

    public void unregister(String code) {
        String normalizedCode = normalize(code);
        if (!normalizedCode.equals(normalize(defaultMethod.getCode()))) {
            methods.remove(normalizedCode);
        }
    }

    public void clear() {
        methods.clear();
        register(defaultMethod);
    }

    public Collection<String> getAvailableCodes() {
        return Collections.unmodifiableSet(methods.keySet());
    }

    private String normalize(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException(UserMessages.EMPTY_AUTH_METHOD_CODE);
        }
        return code.trim().toUpperCase(Locale.ROOT);
    }
}