package com.bank.multi_operator_backend.user.infrastructure.persistence.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.multi_operator_backend.user.infrastructure.persistence.entities.UserPreferenceEntity;

public interface UserPreferenceEntityJpaRepository extends JpaRepository<UserPreferenceEntity, String> {
}