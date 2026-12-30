package com.bank.multi_operator_backend.operator.infrastructure.toolkits.orange;

import com.bank.multi_operator_backend.operator.domain.Notifier;

public class OrangeNotifier implements Notifier {
    @Override
    public void notify(String destination, String message) {
        System.out.println("[ORANGE] -> " + destination + " : " + message);
    }
}