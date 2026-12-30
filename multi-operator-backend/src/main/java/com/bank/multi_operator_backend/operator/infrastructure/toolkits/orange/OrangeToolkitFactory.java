package com.bank.multi_operator_backend.operator.infrastructure.toolkits.orange;

import org.springframework.stereotype.Component;

import com.bank.multi_operator_backend.operator.domain.AccountValidator;
import com.bank.multi_operator_backend.operator.domain.Notifier;
import com.bank.multi_operator_backend.operator.domain.OperatorToolkitFactory;

@Component
public class OrangeToolkitFactory implements OperatorToolkitFactory {
    @Override
    public String getOperatorCode() {
        return "ORANGE";
    }

    @Override
    public AccountValidator createAccountValidator() {
        return new OrangeAccountValidator();
    }

    @Override
    public Notifier createNotifier() {
        return new OrangeNotifier();
    }
}