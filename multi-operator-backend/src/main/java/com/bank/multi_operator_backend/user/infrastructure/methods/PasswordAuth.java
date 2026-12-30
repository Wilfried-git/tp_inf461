package com.bank.multi_operator_backend.user.infrastructure.methods;

import org.springframework.stereotype.Component;

import com.bank.multi_operator_backend.shared.messages.UserMessages;
import com.bank.multi_operator_backend.user.domain.AuthMethod;
import com.bank.multi_operator_backend.user.domain.models.AuthCredentials;
import com.bank.multi_operator_backend.user.domain.models.AuthResult;
import com.bank.multi_operator_backend.user.infrastructure.persistence.entities.AuthCredentialEntity;
import com.bank.multi_operator_backend.user.infrastructure.persistence.repositories.AuthCredentialEntityJpaRepository;
import com.bank.multi_operator_backend.user.infrastructure.security.PasswordHashingService;

@Component
public class PasswordAuth implements AuthMethod {
    private final AuthCredentialEntityJpaRepository credentialRepository;
    private final PasswordHashingService passwordHashingService;

    public PasswordAuth(
            AuthCredentialEntityJpaRepository credentialRepository,
            PasswordHashingService passwordHashingService) {
        this.credentialRepository = credentialRepository;
        this.passwordHashingService = passwordHashingService;
    }

    @Override
    public String getCode() {
        return "PASSWORD";
    }

    @Override
    public void enroll(String userId, AuthCredentials credentials) {
        String hashed = passwordHashingService.hash(credentials.value());
        credentialRepository.save(new AuthCredentialEntity(userId, getCode(), hashed));
    }

    @Override
    public AuthResult authenticate(String userId, AuthCredentials credentials) {
        boolean authenticated = credentials != null
                && credentialRepository.findByUserIdAndMethodCode(userId, getCode())
                        .map(credential -> credential.getSecretPayload())
                        .filter(payload -> passwordHashingService.matches(credentials.value(), payload))
                        .isPresent();

        return authenticated
                ? AuthResult.success(getCode())
                : AuthResult.failure(getCode(), UserMessages.INVALID_CREDENTIALS);
    }
}