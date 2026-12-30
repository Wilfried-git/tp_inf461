package com.bank.multi_operator_backend.user.infrastructure.web.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.bank.multi_operator_backend.user.application.LoginHandler;
import com.bank.multi_operator_backend.user.domain.models.AuthResult;
import com.bank.multi_operator_backend.user.infrastructure.web.UserAuthController;
import com.bank.multi_operator_backend.user.infrastructure.web.request.LoginRequest;

@UserAuthController
public class LoginAction {
    private final LoginHandler loginHandler;

    public LoginAction(LoginHandler loginHandler) {
        this.loginHandler = loginHandler;
    }

    @PostMapping("/login")
    public AuthResult handle(@RequestBody LoginRequest request) {
        return loginHandler.handle(request.userId(), request.credentials());
    }
}