package com.bank.multi_operator_backend.notification.domain.models;

public record NotificationResult(
        boolean success,
        NotificationChannel channel,
        String destination,
        String errorMessage) {

    public static NotificationResult success(NotificationChannel channel, String destination) {
        return new NotificationResult(true, channel, destination, null);
    }

    public static NotificationResult failure(NotificationChannel channel, String destination, String errorMessage) {
        return new NotificationResult(false, channel, destination, errorMessage);
    }
}