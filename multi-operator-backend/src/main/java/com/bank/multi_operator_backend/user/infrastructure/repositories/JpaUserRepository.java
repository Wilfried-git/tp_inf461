package com.bank.multi_operator_backend.user.infrastructure.repositories;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.bank.multi_operator_backend.user.domain.User;
import com.bank.multi_operator_backend.user.domain.repositories.UserRepository;
import com.bank.multi_operator_backend.user.infrastructure.persistence.entities.UserEntity;
import com.bank.multi_operator_backend.user.infrastructure.persistence.repositories.UserEntityJpaRepository;

@Repository
public class JpaUserRepository implements UserRepository {
    private final UserEntityJpaRepository jpaRepository;

    public JpaUserRepository(UserEntityJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<User> ofId(String userId) {
        return jpaRepository.findById(userId)
                .map(entity -> User.restore(entity.getUserId(), entity.getRole()));
    }

    @Override
    public void save(User user) {
        jpaRepository.save(new UserEntity(user.getId(), user.getRole()));
    }
}