package com.bank.multi_operator_backend.operator.domain;

public interface Notifier {
    void notify(String destination, String message);
}