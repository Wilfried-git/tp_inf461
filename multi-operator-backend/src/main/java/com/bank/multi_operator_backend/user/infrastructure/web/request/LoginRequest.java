package com.bank.multi_operator_backend.user.infrastructure.web.request;

import com.bank.multi_operator_backend.user.domain.models.AuthCredentials;

public record LoginRequest(String userId, AuthCredentials credentials) {
}