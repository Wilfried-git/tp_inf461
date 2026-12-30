package com.bank.multi_operator_backend.operator.application;

import com.bank.multi_operator_backend.operator.domain.Operator;
import com.bank.multi_operator_backend.operator.domain.models.SubscriptionResult;

public class SubscriptionHandler {
    public SubscriptionResult handle(String userId, String operatorCode, String accountNumber) {
        Operator operator = Operator.ofCode(operatorCode);
        return operator.subscribe(userId, accountNumber);
    }
}