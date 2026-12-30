package com.bank.multi_operator_backend.user;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.bank.multi_operator_backend.shared.exceptions.EntityNotFoundException;
import com.bank.multi_operator_backend.shared.messages.UserMessages;
import com.bank.multi_operator_backend.user.application.LoginHandler;
import com.bank.multi_operator_backend.user.domain.AuthMethodRegister;
import com.bank.multi_operator_backend.user.domain.User;
import com.bank.multi_operator_backend.user.domain.models.AuthCredentials;
import com.bank.multi_operator_backend.user.domain.models.AuthResult;
import com.bank.multi_operator_backend.user.methods.OtpAuth;
import com.bank.multi_operator_backend.user.repositories.InMemoryUserAuthPreference;
import com.bank.multi_operator_backend.user.repositories.InMemoryUserRepository;

class LoginHandlerTests {
    private final InMemoryUserRepository userRepository = new InMemoryUserRepository();
    private final InMemoryUserAuthPreference authPreference = new InMemoryUserAuthPreference();
    private LoginHandler handler;
    private User user;

    @BeforeEach
    void setUp() {
        OtpAuth otpAuth = new OtpAuth();
        AuthMethodRegister.initialize(List.of(otpAuth), otpAuth);

        user = User.createClient();
        userRepository.users.put(user.getId(), user);
        authPreference.preferences.put(user.getId(), "OTP");
        handler = new LoginHandler(userRepository, authPreference);
    }

    @Test
    void authenticatesWithTheUsersConfiguredMethod() {
        AuthResult result = handler.handle(user.getId(), new AuthCredentials("123456"));

        assertTrue(result.success());
        assertEquals("OTP", result.methodUsed());
    }

    @Test
    void returnsFailureWhenCredentialsAreInvalid() {
        AuthResult result = handler.handle(user.getId(), new AuthCredentials("000000"));

        assertFalse(result.success());
        assertEquals("OTP", result.methodUsed());
        assertEquals(UserMessages.INVALID_OTP_CODE, result.errorMessage());
    }

    @Test
    void rejectsUnknownUsersBeforeAuthenticating() {
        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class,
                () -> handler.handle("unknown-user", new AuthCredentials("123456")));

        assertEquals(UserMessages.userNotFound("unknown-user"), exception.getMessage());
    }

    @Test
    void rejectsUsersWithoutAnAuthenticationPreference() {
        authPreference.preferences.remove(user.getId());

        EntityNotFoundException exception = assertThrows(EntityNotFoundException.class,
                () -> handler.handle(user.getId(), new AuthCredentials("123456")));

        assertEquals(UserMessages.authPreferenceNotFound(user.getId()), exception.getMessage());
    }
}