package com.bank.multi_operator_backend.notification.infrastructure.web.request;

import com.bank.multi_operator_backend.notification.domain.models.NotificationChannel;
import com.bank.multi_operator_backend.notification.domain.models.NotificationPriority;

public record SendNotificationRequest(
        NotificationChannel channel,
        String destination,
        String subject,
        String body,
        NotificationPriority priority,
        String attachmentUrl) {
}