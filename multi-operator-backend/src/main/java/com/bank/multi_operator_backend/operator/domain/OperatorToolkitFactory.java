package com.bank.multi_operator_backend.operator.domain;

public interface OperatorToolkitFactory {
    String getOperatorCode();

    AccountValidator createAccountValidator();

    Notifier createNotifier();
}