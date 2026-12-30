package com.bank.multi_operator_backend.notification.infrastructure.web.controllers;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.bank.multi_operator_backend.notification.application.SendNotificationHandler;
import com.bank.multi_operator_backend.notification.domain.models.NotificationMessage;
import com.bank.multi_operator_backend.notification.domain.models.NotificationResult;
import com.bank.multi_operator_backend.notification.infrastructure.web.NotificationController;
import com.bank.multi_operator_backend.notification.infrastructure.web.request.SendNotificationRequest;

@NotificationController
public class SendNotificationAction {
    private final SendNotificationHandler sendNotificationHandler;

    public SendNotificationAction(SendNotificationHandler sendNotificationHandler) {
        this.sendNotificationHandler = sendNotificationHandler;
    }

    @PostMapping("/send")
    @Operation(summary = "Envoyer une notification via l'adaptateur actif du canal choisi")
    public ResponseEntity<NotificationResult> handle(@RequestBody SendNotificationRequest request) {
        NotificationMessage message = new NotificationMessage(
                request.channel(),
                request.destination(),
                request.subject(),
                request.body(),
                request.priority(),
                request.attachmentUrl());
        NotificationResult result = sendNotificationHandler.handle(message);
        return result.success()
                ? ResponseEntity.ok(result)
                : ResponseEntity.badRequest().body(result);
    }
}