package com.bank.multi_operator_backend.operator.domain;

import java.util.Locale;

import com.bank.multi_operator_backend.operator.domain.models.SubscriptionResult;
import com.bank.multi_operator_backend.shared.messages.OperatorMessages;

public class Operator {
    private final String code;

    private Operator(String code) {
        this.code = code.trim().toUpperCase(Locale.ROOT);
    }

    public static Operator ofCode(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException(OperatorMessages.EMPTY_OPERATOR_CODE);
        }
        return new Operator(code);
    }

    public String getCode() {
        return code;
    }

    public SubscriptionResult subscribe(String userId, String accountNumber) {
        OperatorToolkitFactory toolkit = OperatorToolkitRegistry.getInstance().getToolkit(code);

        AccountValidator validator = toolkit.createAccountValidator();
        if (!validator.validate(accountNumber)) {
            return SubscriptionResult.failure(code, accountNumber);
        }

        Notifier notifier = toolkit.createNotifier();
        notifier.notify(accountNumber, OperatorMessages.subscriptionConfirmed(userId));

        return SubscriptionResult.success(code, accountNumber);
    }
}