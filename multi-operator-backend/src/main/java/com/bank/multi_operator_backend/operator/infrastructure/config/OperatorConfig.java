package com.bank.multi_operator_backend.operator.infrastructure.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.bank.multi_operator_backend.operator.application.SubscriptionHandler;
import com.bank.multi_operator_backend.operator.domain.OperatorToolkitFactory;
import com.bank.multi_operator_backend.operator.domain.OperatorToolkitRegistry;

@Configuration
public class OperatorConfig {
    @Bean
    public OperatorToolkitRegistry operatorToolkitRegistry(List<OperatorToolkitFactory> toolkits) {
        OperatorToolkitRegistry registry = OperatorToolkitRegistry.getInstance();
        registry.clear();
        toolkits.forEach(registry::register);
        return registry;
    }

    @Bean
    public SubscriptionHandler subscriptionHandler() {
        return new SubscriptionHandler();
    }
}