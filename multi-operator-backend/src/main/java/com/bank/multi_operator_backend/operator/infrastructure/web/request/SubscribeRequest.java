package com.bank.multi_operator_backend.operator.infrastructure.web.request;

public record SubscribeRequest(
        String userId,
        String operatorCode,
        String accountNumber) {
}