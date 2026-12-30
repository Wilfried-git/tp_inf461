package com.bank.multi_operator_backend.user;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.bank.multi_operator_backend.user.application.RegisterHandler;
import com.bank.multi_operator_backend.user.domain.AuthMethodRegister;
import com.bank.multi_operator_backend.user.domain.models.AuthCredentials;
import com.bank.multi_operator_backend.user.methods.RecordingPasswordAuth;
import com.bank.multi_operator_backend.user.repositories.InMemoryUserAuthPreference;
import com.bank.multi_operator_backend.user.repositories.InMemoryUserRepository;

class RegisterHandlerTests {
    private final InMemoryUserRepository userRepository = new InMemoryUserRepository();
    private final InMemoryUserAuthPreference authPreference = new InMemoryUserAuthPreference();
    private final RecordingPasswordAuth passwordAuth = new RecordingPasswordAuth();
    private RegisterHandler handler;

    @BeforeEach
    void setUp() {
        AuthMethodRegister.initialize(List.of(passwordAuth), passwordAuth);
        handler = new RegisterHandler(userRepository, authPreference);
    }

    @Test
    void createsUserPreferenceAndEnrollsPassword() {
        RegisterHandler.RegistrationResult result = handler.handle("secret-password");
        String userId = result.userId();

        assertNotNull(userRepository.users.get(userId));
        assertEquals(passwordAuth.getCode(), authPreference.preferences.get(userId));
        assertEquals(passwordAuth.getCode(), result.methodCode());
        assertTrue(passwordAuth.authenticate(userId, new AuthCredentials("secret-password")).success());
        assertFalse(passwordAuth.authenticate("another-user", new AuthCredentials("secret-password")).success());
    }

    @Test
    void singletonAlwaysRetainsItsRequiredDefaultMethod() {
        AuthMethodRegister register = AuthMethodRegister.getInstance();

        assertSame(register, AuthMethodRegister.getInstance());
        assertSame(passwordAuth, register.getDefaultMethod());

        register.clear();

        assertSame(passwordAuth, register.getDefaultMethod());
        assertEquals(List.of(passwordAuth.getCode()), register.getAvailableCodes().stream().toList());

        RecordingPasswordAuth replacementFallback = new RecordingPasswordAuth();
        assertSame(register, AuthMethodRegister.initialize(List.of(replacementFallback), replacementFallback));
        assertSame(replacementFallback, register.getDefaultMethod());
    }
}