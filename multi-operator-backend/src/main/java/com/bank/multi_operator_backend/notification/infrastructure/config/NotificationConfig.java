package com.bank.multi_operator_backend.notification.infrastructure.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.bank.multi_operator_backend.notification.application.SendNotificationHandler;
import com.bank.multi_operator_backend.notification.domain.NotificationSender;
import com.bank.multi_operator_backend.notification.domain.NotificationSenderRegistry;

@Configuration
public class NotificationConfig {

    @Bean
    public NotificationSenderRegistry notificationSenderRegistry(List<NotificationSender> senders) {
        NotificationSenderRegistry registry = NotificationSenderRegistry.getInstance();
        registry.clear();
        senders.forEach(registry::register);
        return registry;
    }

    @Bean
    public SendNotificationHandler sendNotificationHandler() {
        return new SendNotificationHandler();
    }
}