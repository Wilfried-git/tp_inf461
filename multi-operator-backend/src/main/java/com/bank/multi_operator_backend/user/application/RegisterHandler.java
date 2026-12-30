package com.bank.multi_operator_backend.user.application;

import com.bank.multi_operator_backend.user.domain.User;
import com.bank.multi_operator_backend.user.domain.models.AuthCredentials;
import com.bank.multi_operator_backend.user.domain.repositories.UserAuthPreference;
import com.bank.multi_operator_backend.user.domain.repositories.UserRepository;

public class RegisterHandler {
    private final UserRepository userRepository;
    private final UserAuthPreference userAuthPreference;

    public RegisterHandler(
            UserRepository userRepository,
            UserAuthPreference userAuthPreference) {
        this.userRepository = userRepository;
        this.userAuthPreference = userAuthPreference;
    }

    public RegistrationResult handle(String rawPassword) {
        User user = User.createClient();
        userRepository.save(user);

        String methodCode = user.enrollDefault(new AuthCredentials(rawPassword));
        userAuthPreference.saveAuthMethod(user.getId(), methodCode);

        return new RegistrationResult(user.getId(), methodCode);
    }

    public record RegistrationResult(String userId, String methodCode) {
    }
}