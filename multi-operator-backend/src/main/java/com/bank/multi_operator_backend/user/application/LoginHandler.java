package com.bank.multi_operator_backend.user.application;

import com.bank.multi_operator_backend.user.domain.User;
import com.bank.multi_operator_backend.user.domain.models.AuthCredentials;
import com.bank.multi_operator_backend.user.domain.models.AuthResult;
import com.bank.multi_operator_backend.user.domain.repositories.UserAuthPreference;
import com.bank.multi_operator_backend.user.domain.repositories.UserRepository;
import com.bank.multi_operator_backend.shared.exceptions.EntityNotFoundException;
import com.bank.multi_operator_backend.shared.messages.UserMessages;

public class LoginHandler {
    final UserRepository userRepo;
    final UserAuthPreference userPref;

    public LoginHandler(UserRepository userRepo, UserAuthPreference userPref) {
        this.userRepo = userRepo;
        this.userPref = userPref;
    }

    public AuthResult handle(String userId, AuthCredentials credentials) {
        User user = userRepo.ofId(userId)
                .orElseThrow(() -> new EntityNotFoundException(UserMessages.userNotFound(userId)));
        String method = userPref.getAuthMethod(userId)
                .orElseThrow(() -> new EntityNotFoundException(UserMessages.authPreferenceNotFound(userId)));
        return user.authenticate(method, credentials);
    }
}
