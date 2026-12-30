package com.bank.multi_operator_backend.user.infrastructure.repositories;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.bank.multi_operator_backend.user.domain.repositories.UserAuthPreference;
import com.bank.multi_operator_backend.user.infrastructure.persistence.entities.UserPreferenceEntity;
import com.bank.multi_operator_backend.user.infrastructure.persistence.repositories.UserPreferenceEntityJpaRepository;

@Repository
public class JpaUserAuthPreference implements UserAuthPreference {
    private final UserPreferenceEntityJpaRepository jpaRepository;

    public JpaUserAuthPreference(UserPreferenceEntityJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<String> getAuthMethod(String userId) {
        return jpaRepository.findById(userId)
                .map(entity -> entity.getAuthMethodCode());
    }

    @Override
    public void saveAuthMethod(String userId, String methodCode) {
        jpaRepository.save(new UserPreferenceEntity(userId, methodCode));
    }
}