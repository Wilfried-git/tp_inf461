package com.bank.multi_operator_backend.operator.infrastructure.toolkits.mtn;

import com.bank.multi_operator_backend.operator.domain.Notifier;

public class MtnNotifier implements Notifier {
    @Override
    public void notify(String destination, String message) {
        System.out.println("[MTN] -> " + destination + " : " + message);
    }
}