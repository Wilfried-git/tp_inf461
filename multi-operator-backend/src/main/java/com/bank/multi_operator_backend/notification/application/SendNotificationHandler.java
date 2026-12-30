package com.bank.multi_operator_backend.notification.application;

import com.bank.multi_operator_backend.notification.domain.NotificationSender;
import com.bank.multi_operator_backend.notification.domain.NotificationSenderRegistry;
import com.bank.multi_operator_backend.notification.domain.models.NotificationMessage;
import com.bank.multi_operator_backend.notification.domain.models.NotificationResult;
import com.bank.multi_operator_backend.shared.messages.NotificationMessages;

public class SendNotificationHandler {
    public NotificationResult handle(NotificationMessage message) {
        if (message == null) {
            throw new IllegalArgumentException(NotificationMessages.NULL_MESSAGE);
        }
        NotificationSender sender = NotificationSenderRegistry.getInstance().getSender(message.channel());
        return sender.send(message);
    }
}