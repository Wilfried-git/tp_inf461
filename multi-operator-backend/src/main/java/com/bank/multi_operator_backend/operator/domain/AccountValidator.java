package com.bank.multi_operator_backend.operator.domain;

public interface AccountValidator {
    boolean validate(String accountNumber);
}