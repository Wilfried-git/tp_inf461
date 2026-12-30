package com.bank.multi_operator_backend.notification.senders;

import java.util.ArrayList;
import java.util.List;

import com.bank.multi_operator_backend.notification.domain.NotificationSender;
import com.bank.multi_operator_backend.notification.domain.models.NotificationChannel;
import com.bank.multi_operator_backend.notification.domain.models.NotificationMessage;
import com.bank.multi_operator_backend.notification.domain.models.NotificationResult;

public class ProviderAJsonAdapter implements NotificationSender {
    public final List<String> sentPayloads = new ArrayList<>();

    @Override
    public NotificationChannel getChannel() {
        return NotificationChannel.SMS;
    }

    @Override
    public NotificationResult send(NotificationMessage message) {
        String jsonPayload = "{\"to\":\"" + message.destination() + "\",\"body\":\"" + message.body() + "\"}";
        sentPayloads.add(jsonPayload);
        return NotificationResult.success(getChannel(), message.destination());
    }
}