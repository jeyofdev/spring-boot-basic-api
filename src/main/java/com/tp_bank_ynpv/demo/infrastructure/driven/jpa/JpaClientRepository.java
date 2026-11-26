package com.tp_bank_ynpv.demo.infrastructure.driven.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaClientRepository extends JpaRepository<ClientEntity, String> {

    boolean existsByFirstNameAndLastName(
            String firstName,
            String lastName
    );
}