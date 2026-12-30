package com.bank.multi_operator_backend.user.domain.repositories;

import java.util.Optional;

public interface UserAuthPreference {
    Optional<String> getAuthMethod(String userId);

    void saveAuthMethod(String userId, String methodCode);
}