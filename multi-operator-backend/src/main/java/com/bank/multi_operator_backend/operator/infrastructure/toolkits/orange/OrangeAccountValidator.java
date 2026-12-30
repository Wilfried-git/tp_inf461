package com.bank.multi_operator_backend.operator.infrastructure.toolkits.orange;

import com.bank.multi_operator_backend.operator.domain.AccountValidator;

public class OrangeAccountValidator implements AccountValidator {
    @Override
    public boolean validate(String accountNumber) {
        return accountNumber != null && accountNumber.matches("^69\\d{7}$");
    }
}