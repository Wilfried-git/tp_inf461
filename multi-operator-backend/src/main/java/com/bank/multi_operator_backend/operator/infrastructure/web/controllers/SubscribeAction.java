package com.bank.multi_operator_backend.operator.infrastructure.web.controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.bank.multi_operator_backend.operator.application.SubscriptionHandler;
import com.bank.multi_operator_backend.operator.domain.models.SubscriptionResult;
import com.bank.multi_operator_backend.operator.infrastructure.web.OperatorController;
import com.bank.multi_operator_backend.operator.infrastructure.web.request.SubscribeRequest;

@OperatorController
public class SubscribeAction {
    private final SubscriptionHandler subscriptionHandler;

    public SubscribeAction(SubscriptionHandler subscriptionHandler) {
        this.subscriptionHandler = subscriptionHandler;
    }

    @PostMapping("/subscribe")
    @Operation(summary = "Valider et souscrire un compte auprès d'un opérateur")
    public ResponseEntity<SubscriptionResult> handle(@RequestBody SubscribeRequest request) {
        SubscriptionResult result = subscriptionHandler.handle(
                request.userId(),
                request.operatorCode(),
                request.accountNumber());
        return result.success()
                ? ResponseEntity.ok(result)
                : ResponseEntity.badRequest().body(result);
    }
}