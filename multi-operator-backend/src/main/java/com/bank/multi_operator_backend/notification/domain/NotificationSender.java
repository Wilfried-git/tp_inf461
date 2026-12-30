package com.bank.multi_operator_backend.notification.domain;

import com.bank.multi_operator_backend.notification.domain.models.NotificationChannel;
import com.bank.multi_operator_backend.notification.domain.models.NotificationMessage;
import com.bank.multi_operator_backend.notification.domain.models.NotificationResult;

public interface NotificationSender {
    NotificationChannel getChannel();

    NotificationResult send(NotificationMessage message);
}