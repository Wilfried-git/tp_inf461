package com.bank.multi_operator_backend.operator.infrastructure.toolkits.mtn;

import com.bank.multi_operator_backend.operator.domain.AccountValidator;

public class MtnAccountValidator implements AccountValidator {
    @Override
    public boolean validate(String accountNumber) {
        return accountNumber != null && accountNumber.matches("^67\\d{7}$");
    }
}