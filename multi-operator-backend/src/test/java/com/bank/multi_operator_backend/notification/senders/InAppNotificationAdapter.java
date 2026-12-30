package com.bank.multi_operator_backend.notification.senders;

import java.util.ArrayList;
import java.util.List;

import com.bank.multi_operator_backend.notification.domain.NotificationSender;
import com.bank.multi_operator_backend.notification.domain.models.NotificationChannel;
import com.bank.multi_operator_backend.notification.domain.models.NotificationMessage;
import com.bank.multi_operator_backend.notification.domain.models.NotificationResult;

public class InAppNotificationAdapter implements NotificationSender {
    public final List<NotificationMessage> receivedMessages = new ArrayList<>();

    @Override
    public NotificationChannel getChannel() {
        return NotificationChannel.APP;
    }

    @Override
    public NotificationResult send(NotificationMessage message) {
        receivedMessages.add(message);
        return NotificationResult.success(getChannel(), message.destination());
    }
}