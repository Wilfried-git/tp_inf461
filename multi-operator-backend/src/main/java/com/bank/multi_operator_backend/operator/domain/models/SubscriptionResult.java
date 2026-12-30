package com.bank.multi_operator_backend.operator.domain.models;

import com.bank.multi_operator_backend.shared.messages.OperatorMessages;

public record SubscriptionResult(
        boolean success,
        String operatorCode,
        String accountNumber,
        String errorMessage) {

    public static SubscriptionResult success(String operatorCode, String accountNumber) {
        return new SubscriptionResult(true, operatorCode, accountNumber, null);
    }

    public static SubscriptionResult failure(String operatorCode, String accountNumber) {
        return new SubscriptionResult(
                false,
                operatorCode,
                accountNumber,
                OperatorMessages.invalidAccountForOperator(accountNumber, operatorCode));
    }
}