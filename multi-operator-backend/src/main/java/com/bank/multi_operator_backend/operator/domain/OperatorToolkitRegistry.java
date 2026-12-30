package com.bank.multi_operator_backend.operator.domain;

import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import com.bank.multi_operator_backend.shared.exceptions.EntityNotFoundException;
import com.bank.multi_operator_backend.shared.messages.OperatorMessages;

public class OperatorToolkitRegistry {
    private static final OperatorToolkitRegistry INSTANCE = new OperatorToolkitRegistry();
    private final Map<String, OperatorToolkitFactory> toolkits = new ConcurrentHashMap<>();

    private OperatorToolkitRegistry() {
    }

    public static OperatorToolkitRegistry getInstance() {
        return INSTANCE;
    }

    public void register(OperatorToolkitFactory toolkitFactory) {
        String key = normalize(toolkitFactory.getOperatorCode());
        if (toolkits.putIfAbsent(key, toolkitFactory) != null) {
            throw new IllegalStateException(OperatorMessages.operatorAlreadyRegistered(key));
        }
    }

    public OperatorToolkitFactory getToolkit(String operatorCode) {
        String key = normalize(operatorCode);
        OperatorToolkitFactory toolkit = toolkits.get(key);
        if (toolkit == null) {
            throw new EntityNotFoundException(OperatorMessages.operatorNotRegistered(key));
        }
        return toolkit;
    }

    public void unregister(String operatorCode) {
        toolkits.remove(normalize(operatorCode));
    }

    public Collection<String> getAvailableCodes() {
        return Collections.unmodifiableSet(toolkits.keySet());
    }

    public void clear() {
        toolkits.clear();
    }

    private String normalize(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException(OperatorMessages.EMPTY_OPERATOR_CODE);
        }
        return code.trim().toUpperCase(Locale.ROOT);
    }
}