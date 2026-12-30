package com.bank.multi_operator_backend.notification.infrastructure.adapters.sms;

import org.springframework.stereotype.Component;

import com.bank.multi_operator_backend.notification.domain.NotificationSender;
import com.bank.multi_operator_backend.notification.domain.models.NotificationChannel;
import com.bank.multi_operator_backend.notification.domain.models.NotificationMessage;
import com.bank.multi_operator_backend.notification.domain.models.NotificationResult;

@Component
public class JsonSmsAdapter implements NotificationSender {

    @Override
    public NotificationChannel getChannel() {
        return NotificationChannel.SMS;
    }

    @Override
    public NotificationResult send(NotificationMessage message) {
        String jsonPayload = "{\"to\":\"" + message.destination() + "\",\"body\":\"" + message.body() + "\"}";
        System.out.println("[HTTP POST JSON -> Provider A] " + jsonPayload);
        return NotificationResult.success(getChannel(), message.destination());
    }
}