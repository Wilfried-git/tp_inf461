package com.bank.multi_operator_backend.notification.domain;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.bank.multi_operator_backend.notification.domain.models.NotificationChannel;
import com.bank.multi_operator_backend.shared.exceptions.EntityNotFoundException;
import com.bank.multi_operator_backend.shared.messages.NotificationMessages;

public class NotificationSenderRegistry {
    private static final NotificationSenderRegistry INSTANCE = new NotificationSenderRegistry();
    private final Map<NotificationChannel, NotificationSender> senders = new ConcurrentHashMap<>();

    private NotificationSenderRegistry() {
    }

    public static NotificationSenderRegistry getInstance() {
        return INSTANCE;
    }

    public void register(NotificationSender sender) {
        NotificationChannel channel = sender.getChannel();
        if (senders.putIfAbsent(channel, sender) != null) {
            throw new IllegalStateException(NotificationMessages.senderAlreadyRegistered(channel.name()));
        }
    }

    public void replace(NotificationSender sender) {
        senders.put(sender.getChannel(), sender);
    }

    public NotificationSender getSender(NotificationChannel channel) {
        NotificationSender sender = senders.get(channel);
        if (sender == null) {
            throw new EntityNotFoundException(NotificationMessages.senderNotRegistered(channel.name()));
        }
        return sender;
    }

    public Collection<NotificationChannel> getAvailableChannels() {
        return Collections.unmodifiableSet(senders.keySet());
    }

    public void clear() {
        senders.clear();
    }
}