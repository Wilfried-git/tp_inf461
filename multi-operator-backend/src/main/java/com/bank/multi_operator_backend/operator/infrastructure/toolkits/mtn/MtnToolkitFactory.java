package com.bank.multi_operator_backend.operator.infrastructure.toolkits.mtn;

import org.springframework.stereotype.Component;

import com.bank.multi_operator_backend.operator.domain.AccountValidator;
import com.bank.multi_operator_backend.operator.domain.Notifier;
import com.bank.multi_operator_backend.operator.domain.OperatorToolkitFactory;

@Component
public class MtnToolkitFactory implements OperatorToolkitFactory {
    @Override
    public String getOperatorCode() {
        return "MTN";
    }

    @Override
    public AccountValidator createAccountValidator() {
        return new MtnAccountValidator();
    }

    @Override
    public Notifier createNotifier() {
        return new MtnNotifier();
    }
}