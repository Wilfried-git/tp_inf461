package com.bank.multi_operator_backend.notification;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.bank.multi_operator_backend.notification.application.SendNotificationHandler;
import com.bank.multi_operator_backend.notification.domain.NotificationSenderRegistry;
import com.bank.multi_operator_backend.notification.domain.models.NotificationChannel;
import com.bank.multi_operator_backend.notification.domain.models.NotificationMessage;
import com.bank.multi_operator_backend.notification.domain.models.NotificationResult;
import com.bank.multi_operator_backend.notification.senders.InAppNotificationAdapter;
import com.bank.multi_operator_backend.notification.senders.ProviderAJsonAdapter;
import com.bank.multi_operator_backend.notification.senders.ProviderBSoapAdapter;
import com.bank.multi_operator_backend.notification.senders.ProviderCUrlAdapter;
import com.bank.multi_operator_backend.shared.exceptions.EntityNotFoundException;

class SendNotificationHandlerTests {
    private final NotificationSenderRegistry registry = NotificationSenderRegistry.getInstance();
    private final ProviderAJsonAdapter providerA = new ProviderAJsonAdapter();
    private final ProviderBSoapAdapter providerB = new ProviderBSoapAdapter();
    private final ProviderCUrlAdapter providerC = new ProviderCUrlAdapter();
    private final InAppNotificationAdapter inAppAdapter = new InAppNotificationAdapter();
    private SendNotificationHandler handler;

    @BeforeEach
    void setUp() {
        registry.clear();
        registry.register(providerA);
        registry.register(inAppAdapter);
        handler = new SendNotificationHandler();
    }

    @Test
    void should_register_and_retrieve_sender_by_channel() {
        assertSame(providerA, registry.getSender(NotificationChannel.SMS));
        assertSame(inAppAdapter, registry.getSender(NotificationChannel.APP));
    }

    @Test
    void should_send_sms_uniformly_via_json_adapter() {
        NotificationMessage sms = NotificationMessage.sms("691234567", "OTP 1234");
        NotificationResult result = handler.handle(sms);

        assertTrue(result.success());
        assertEquals(NotificationChannel.SMS, result.channel());
        assertEquals("691234567", result.destination());
        assertNull(result.errorMessage());

        assertEquals(1, providerA.sentPayloads.size());
        assertEquals("{\"to\":\"691234567\",\"body\":\"OTP 1234\"}", providerA.sentPayloads.get(0));
    }

    @Test
    void should_replace_provider_dynamically_without_modifying_handler() {
        registry.replace(providerB);

        NotificationMessage sms = NotificationMessage.sms("691234567", "OTP 5678");
        NotificationResult result = handler.handle(sms);

        assertTrue(result.success());
        assertEquals(NotificationChannel.SMS, result.channel());
        assertTrue(providerA.sentPayloads.isEmpty());
        assertEquals(1, providerB.sentPayloads.size());
        assertTrue(providerB.sentPayloads.get(0).contains("<soap:Envelope>"));
    }

    @Test
    void should_add_custom_url_provider_without_modifying_domain() {
        registry.replace(providerC);

        NotificationMessage sms = NotificationMessage.sms("671234567", "Alerte");
        NotificationResult result = handler.handle(sms);

        assertTrue(result.success());
        assertEquals(1, providerC.sentUrls.size());
        assertTrue(providerC.sentUrls.get(0).startsWith("https://api.sms-c.local/send?phone=671234567"));
    }

    @Test
    void should_route_notification_to_correct_channel() {
        NotificationMessage inApp = NotificationMessage.inApp("user-1", "Bienvenue");
        NotificationResult result = handler.handle(inApp);

        assertTrue(result.success());
        assertEquals(NotificationChannel.APP, result.channel());
        assertEquals(1, inAppAdapter.receivedMessages.size());
        assertEquals("Bienvenue", inAppAdapter.receivedMessages.get(0).body());
        assertTrue(providerA.sentPayloads.isEmpty());
    }

    @Test
    void should_throw_exception_when_message_is_null() {
        assertThrows(IllegalArgumentException.class, () -> handler.handle(null));
    }

    @Test
    void should_throw_exception_for_unregistered_channel() {
        registry.clear();
        NotificationMessage email = NotificationMessage.email("client@bank.com", "Sujet", "Corps");

        assertThrows(EntityNotFoundException.class, () -> handler.handle(email));
    }

    @Test
    void should_prevent_duplicate_registration_for_same_channel() {
        assertSame(registry, NotificationSenderRegistry.getInstance());
        assertThrows(IllegalStateException.class, () -> registry.register(providerB));
    }
}