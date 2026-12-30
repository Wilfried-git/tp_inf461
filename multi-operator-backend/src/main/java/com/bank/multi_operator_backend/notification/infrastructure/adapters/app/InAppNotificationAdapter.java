package com.bank.multi_operator_backend.notification.infrastructure.adapters.app;

import org.springframework.stereotype.Component;

import com.bank.multi_operator_backend.notification.domain.NotificationSender;
import com.bank.multi_operator_backend.notification.domain.models.NotificationChannel;
import com.bank.multi_operator_backend.notification.domain.models.NotificationMessage;
import com.bank.multi_operator_backend.notification.domain.models.NotificationResult;

@Component
public class InAppNotificationAdapter implements NotificationSender {

    @Override
    public NotificationChannel getChannel() {
        return NotificationChannel.APP;
    }

    @Override
    public NotificationResult send(NotificationMessage message) {
        System.out.println("[IN-APP -> userId=" + message.destination() + "] "
                + message.body() + " (priority=" + message.priority() + ")");
        return NotificationResult.success(getChannel(), message.destination());
    }
}