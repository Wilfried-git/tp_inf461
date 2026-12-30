package com.bank.multi_operator_backend.shared.exceptions;

public class EntityNotFoundException extends ApplicationException {
    public EntityNotFoundException(String message) {
        super(message);
    }
}