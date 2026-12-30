package com.bank.multi_operator_backend.notification.infrastructure.adapters.sms;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import com.bank.multi_operator_backend.notification.domain.NotificationSender;
import com.bank.multi_operator_backend.notification.domain.models.NotificationChannel;
import com.bank.multi_operator_backend.notification.domain.models.NotificationMessage;
import com.bank.multi_operator_backend.notification.domain.models.NotificationResult;

public class UrlSmsAdapter implements NotificationSender {

    @Override
    public NotificationChannel getChannel() {
        return NotificationChannel.SMS;
    }

    @Override
    public NotificationResult send(NotificationMessage message) {
        String encodedBody = URLEncoder.encode(message.body(), StandardCharsets.UTF_8);
        String url = "https://api.sms-c.local/send?phone=" + message.destination() + "&txt=" + encodedBody;
        System.out.println("[HTTP GET URL -> Provider C] " + url);
        return NotificationResult.success(getChannel(), message.destination());
    }
}