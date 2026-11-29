package com.tp_bank_ynpv.demo.infrastructure.driving.dto.account;

import com.tp_bank_ynpv.demo.domain.model.Account;
import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.type.AccountTypeEnum;
import com.tp_bank_ynpv.demo.infrastructure.driven.jpa.entity.AccountEntity;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.client.ClientSummaryDTO;

import java.math.BigDecimal;

public record AccountDTO(
        String id,
        ClientSummaryDTO client,
        BigDecimal balance,
        AccountTypeEnum type,
        String name
) {
    public static AccountDTO from(Account account, Client client) {
        return new AccountDTO(
                account.id(),
                ClientSummaryDTO.from(client),
                account.balance(),
                account.type(),
                account.name()
        );
    }

    public static Account toDomain(AccountEntity entity) {
        return new Account(
                entity.getId(),
                entity.getClientId(),
                entity.getBalance(),
                entity.getType(),
                entity.getName()
        );
    }

    public static AccountEntity toEntity(Account account) {
        return new AccountEntity(
                account.id(),
                account.clientId(),
                account.balance(),
                account.type(),
                account.name()
        );
    }
}