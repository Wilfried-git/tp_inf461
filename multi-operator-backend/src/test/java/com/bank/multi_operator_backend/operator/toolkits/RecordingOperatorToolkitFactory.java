package com.bank.multi_operator_backend.operator.toolkits;

import java.util.ArrayList;
import java.util.List;

import com.bank.multi_operator_backend.operator.domain.AccountValidator;
import com.bank.multi_operator_backend.operator.domain.Notifier;
import com.bank.multi_operator_backend.operator.domain.OperatorToolkitFactory;

public class RecordingOperatorToolkitFactory implements OperatorToolkitFactory {
    private final String operatorCode;
    private final String accountPrefix;
    public final List<String> notifications = new ArrayList<>();

    public RecordingOperatorToolkitFactory(String operatorCode, String accountPrefix) {
        this.operatorCode = operatorCode;
        this.accountPrefix = accountPrefix;
    }

    @Override
    public String getOperatorCode() {
        return operatorCode;
    }

    @Override
    public AccountValidator createAccountValidator() {
        return accountNumber -> accountNumber != null && accountNumber.startsWith(accountPrefix);
    }

    @Override
    public Notifier createNotifier() {
        return (destination, message) -> notifications.add("[" + operatorCode + "] " + destination + ": " + message);
    }
}