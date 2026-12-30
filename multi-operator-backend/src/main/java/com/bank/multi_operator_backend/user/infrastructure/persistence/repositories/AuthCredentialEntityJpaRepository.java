package com.bank.multi_operator_backend.user.infrastructure.persistence.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.multi_operator_backend.user.infrastructure.persistence.entities.AuthCredentialEntity;
import com.bank.multi_operator_backend.user.infrastructure.persistence.entities.AuthCredentialId;

public interface AuthCredentialEntityJpaRepository
        extends JpaRepository<AuthCredentialEntity, AuthCredentialId> {
    Optional<AuthCredentialEntity> findByUserIdAndMethodCode(String userId, String methodCode);
}