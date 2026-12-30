package com.bank.multi_operator_backend.user.infrastructure.web.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.bank.multi_operator_backend.user.application.RegisterHandler;
import com.bank.multi_operator_backend.user.infrastructure.web.UserAuthController;
import com.bank.multi_operator_backend.user.infrastructure.web.request.RegisterRequest;
import com.bank.multi_operator_backend.user.infrastructure.web.response.RegisterResponse;

@UserAuthController
public class RegisterAction {
    private final RegisterHandler registerHandler;

    public RegisterAction(RegisterHandler registerHandler) {
        this.registerHandler = registerHandler;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @Transactional
    public RegisterResponse handle(@RequestBody RegisterRequest request) {
        RegisterHandler.RegistrationResult result = registerHandler.handle(request.password());
        return new RegisterResponse(result.userId(), result.methodCode());
    }
}