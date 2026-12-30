package com.bank.multi_operator_backend.notification.senders;

import java.util.ArrayList;
import java.util.List;

import com.bank.multi_operator_backend.notification.domain.NotificationSender;
import com.bank.multi_operator_backend.notification.domain.models.NotificationChannel;
import com.bank.multi_operator_backend.notification.domain.models.NotificationMessage;
import com.bank.multi_operator_backend.notification.domain.models.NotificationResult;

public class ProviderCUrlAdapter implements NotificationSender {
    public final List<String> sentUrls = new ArrayList<>();

    @Override
    public NotificationChannel getChannel() {
        return NotificationChannel.SMS;
    }

    @Override
    public NotificationResult send(NotificationMessage message) {
        String url = "https://api.sms-c.local/send?phone=" + message.destination() + "&txt=" + message.body();
        sentUrls.add(url);
        return NotificationResult.success(getChannel(), message.destination());
    }
}