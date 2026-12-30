package com.bank.multi_operator_backend.user.repositories;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.bank.multi_operator_backend.user.domain.repositories.UserAuthPreference;

public class InMemoryUserAuthPreference implements UserAuthPreference {
    public final Map<String, String> preferences = new HashMap<>();

    @Override
    public Optional<String> getAuthMethod(String userId) {
        return Optional.ofNullable(preferences.get(userId));
    }

    @Override
    public void saveAuthMethod(String userId, String methodCode) {
        preferences.put(userId, methodCode);
    }
}