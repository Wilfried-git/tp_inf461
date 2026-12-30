package com.bank.multi_operator_backend.user.repositories;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.bank.multi_operator_backend.user.domain.User;
import com.bank.multi_operator_backend.user.domain.repositories.UserRepository;

public class InMemoryUserRepository implements UserRepository {
    public final Map<String, User> users = new HashMap<>();

    @Override
    public Optional<User> ofId(String userId) {
        return Optional.ofNullable(users.get(userId));
    }

    @Override
    public void save(User user) {
        users.put(user.getId(), user);
    }
}