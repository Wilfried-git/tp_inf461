package com.bank.multi_operator_backend.operator;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.bank.multi_operator_backend.operator.application.SubscriptionHandler;
import com.bank.multi_operator_backend.operator.domain.OperatorToolkitRegistry;
import com.bank.multi_operator_backend.operator.domain.models.SubscriptionResult;
import com.bank.multi_operator_backend.operator.toolkits.RecordingOperatorToolkitFactory;
import com.bank.multi_operator_backend.shared.exceptions.EntityNotFoundException;
import com.bank.multi_operator_backend.shared.messages.OperatorMessages;

class SubscriptionHandlerTests {
    private final OperatorToolkitRegistry registry = OperatorToolkitRegistry.getInstance();
    private final RecordingOperatorToolkitFactory orangeToolkit = new RecordingOperatorToolkitFactory("ORANGE", "69");
    private final RecordingOperatorToolkitFactory mtnToolkit = new RecordingOperatorToolkitFactory("MTN", "67");
    private SubscriptionHandler handler;

    @BeforeEach
    void setUp() {
        registry.clear();
        registry.register(orangeToolkit);
        registry.register(mtnToolkit);
        handler = new SubscriptionHandler();
    }

    @Test
    void subscribesAndNotifiesWhenAccountIsValidForOperator() {
        SubscriptionResult result = handler.handle("user-1", "ORANGE", "691234567");

        assertTrue(result.success());
        assertEquals("ORANGE", result.operatorCode());
        assertEquals("691234567", result.accountNumber());
        assertNull(result.errorMessage());

        assertEquals(1, orangeToolkit.notifications.size());
        assertTrue(orangeToolkit.notifications.get(0).contains("user-1"));
        assertTrue(mtnToolkit.notifications.isEmpty());
    }

    @Test
    void failsWithoutNotifyingWhenAccountDoesNotMatchOperatorFamily() {
        SubscriptionResult result = handler.handle("user-1", "ORANGE", "671234567");

        assertFalse(result.success());
        assertEquals("ORANGE", result.operatorCode());
        assertEquals(OperatorMessages.invalidAccountForOperator("671234567", "ORANGE"), result.errorMessage());

        assertTrue(orangeToolkit.notifications.isEmpty());
        assertTrue(mtnToolkit.notifications.isEmpty());
    }

    @Test
    void switchesDynamicallyBetweenOperatorsWithoutChangingHandler() {
        SubscriptionResult orangeResult = handler.handle("user-1", "ORANGE", "691234567");
        SubscriptionResult mtnResult = handler.handle("user-2", "MTN", "671234567");

        assertTrue(orangeResult.success());
        assertEquals("ORANGE", orangeResult.operatorCode());
        assertEquals(1, orangeToolkit.notifications.size());

        assertTrue(mtnResult.success());
        assertEquals("MTN", mtnResult.operatorCode());
        assertEquals(1, mtnToolkit.notifications.size());
    }

    @Test
    void throwsEntityNotFoundWhenOperatorIsNotRegistered() {
        assertThrows(EntityNotFoundException.class, () -> handler.handle("user-1", "UNKNOWN", "691234567"));
    }

    @Test
    void singletonRegistryPreventsDuplicateRegistrationAndReturnsSameInstance() {
        assertSame(registry, OperatorToolkitRegistry.getInstance());
        assertThrows(IllegalStateException.class,
                () -> registry.register(new RecordingOperatorToolkitFactory("orange", "69")));
    }
}