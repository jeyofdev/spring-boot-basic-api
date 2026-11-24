package com.tp_bank_ynpv.demo.domain.model;


import com.tp_bank_ynpv.demo.domain.type.AccountTypeEnum;

import java.math.BigDecimal;

public record Account(
        String id,
        String clientId,
        BigDecimal balance,
        AccountTypeEnum type,
        String name
) {
    public Account {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Account ID is required");
        }

        if (clientId == null || clientId.isBlank()) {
            throw new IllegalArgumentException("Client ID is required");
        }

        if (balance == null || balance.signum() < 0) {
            throw new IllegalArgumentException("Invalid account balance");
        }

        if (type == null) {
            throw new IllegalArgumentException("Account type is required");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Account name is required");
        }
    }
}

