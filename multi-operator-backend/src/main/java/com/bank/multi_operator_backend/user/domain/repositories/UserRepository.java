package com.bank.multi_operator_backend.user.domain.repositories;

import java.util.Optional;

import com.bank.multi_operator_backend.user.domain.User;

public interface UserRepository {
    Optional<User> ofId(String userId);

    void save(User user);
}
