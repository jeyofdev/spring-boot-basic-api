package com.tp_bank_ynpv.demo.infrastructure.driven.jpa.repository.client;

import com.tp_bank_ynpv.demo.infrastructure.driven.jpa.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaClientSpringRepository extends JpaRepository<ClientEntity, String> {
    boolean existsByFirstNameAndLastName(
            String firstName,
            String lastName
    );
}