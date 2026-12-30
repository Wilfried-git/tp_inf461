package com.bank.multi_operator_backend.notification.domain.models;

import com.bank.multi_operator_backend.shared.messages.NotificationMessages;

public record NotificationMessage(
        NotificationChannel channel,
        String destination,
        String subject,
        String body,
        NotificationPriority priority,
        String attachmentUrl) {

    public NotificationMessage {
        if (channel == null) {
            throw new IllegalArgumentException(NotificationMessages.NULL_CHANNEL);
        }
        if (destination == null || destination.isBlank()) {
            throw new IllegalArgumentException(NotificationMessages.EMPTY_DESTINATION);
        }
        if (body == null || body.isBlank()) {
            throw new IllegalArgumentException(NotificationMessages.EMPTY_BODY);
        }
        if (priority == null) {
            priority = NotificationPriority.NORMAL;
        }
    }

    public static NotificationMessage sms(String phoneNumber, String body) {
        return new NotificationMessage(
                NotificationChannel.SMS, phoneNumber, null, body, NotificationPriority.NORMAL, null);
    }

    public static NotificationMessage email(String email, String subject, String body) {
        return new NotificationMessage(
                NotificationChannel.EMAIL, email, subject, body, NotificationPriority.NORMAL, null);
    }

    public static NotificationMessage inApp(String userId, String body) {
        return new NotificationMessage(
                NotificationChannel.APP, userId, null, body, NotificationPriority.NORMAL, null);
    }

    public static NotificationMessage push(String deviceToken, String title, String body) {
        return new NotificationMessage(
                NotificationChannel.PUSH, deviceToken, title, body, NotificationPriority.NORMAL, null);
    }
}