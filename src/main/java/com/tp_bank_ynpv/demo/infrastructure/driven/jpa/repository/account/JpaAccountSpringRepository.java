package com.tp_bank_ynpv.demo.infrastructure.driven.jpa.repository.account;

import com.tp_bank_ynpv.demo.infrastructure.driven.jpa.entity.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaAccountSpringRepository extends JpaRepository<AccountEntity, String> {
    List<AccountEntity> findAllByClientId(String clientId);

    boolean existsByClientId(String clientId);
}