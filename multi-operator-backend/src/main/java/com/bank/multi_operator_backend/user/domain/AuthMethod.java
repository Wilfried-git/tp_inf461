package com.bank.multi_operator_backend.user.domain;

import com.bank.multi_operator_backend.user.domain.models.AuthCredentials;
import com.bank.multi_operator_backend.user.domain.models.AuthResult;

public interface AuthMethod {
    String getCode();

    void enroll(String userId, AuthCredentials credentials);

    AuthResult authenticate(String userId, AuthCredentials credentials);
}
