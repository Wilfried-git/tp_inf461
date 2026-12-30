package com.bank.multi_operator_backend.user.methods;

import com.bank.multi_operator_backend.user.domain.AuthMethod;
import com.bank.multi_operator_backend.user.domain.models.AuthCredentials;
import com.bank.multi_operator_backend.user.domain.models.AuthResult;
import com.bank.multi_operator_backend.shared.messages.UserMessages;

public class OtpAuth implements AuthMethod {
    @Override
    public String getCode() {
        return "OTP";
    }

    @Override
    public void enroll(String userId, AuthCredentials credentials) {
    }

    @Override
    public AuthResult authenticate(String userId, AuthCredentials credentials) {
        return credentials != null && "123456".equals(credentials.value())
                ? AuthResult.success(getCode())
                : AuthResult.failure(getCode(), UserMessages.INVALID_OTP_CODE);
    }
}