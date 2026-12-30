package com.bank.multi_operator_backend.user.infrastructure.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.bank.multi_operator_backend.user.application.LoginHandler;
import com.bank.multi_operator_backend.user.application.RegisterHandler;
import com.bank.multi_operator_backend.user.domain.AuthMethod;
import com.bank.multi_operator_backend.user.domain.AuthMethodRegister;
import com.bank.multi_operator_backend.user.infrastructure.methods.PasswordAuth;
import com.bank.multi_operator_backend.user.domain.repositories.UserAuthPreference;
import com.bank.multi_operator_backend.user.domain.repositories.UserRepository;

@Configuration
public class AuthMethodConfig {

    @Bean
    public AuthMethodRegister authMethodRegister(List<AuthMethod> methods, PasswordAuth defaultMethod) {
        return AuthMethodRegister.initialize(methods, defaultMethod);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder(12);
    }

    @Bean
    public LoginHandler loginHandler(UserRepository userRepository, UserAuthPreference authPreference) {
        return new LoginHandler(userRepository, authPreference);
    }

    @Bean
    public RegisterHandler registerHandler(UserRepository userRepository, UserAuthPreference authPreference) {
        return new RegisterHandler(userRepository, authPreference);
    }
}