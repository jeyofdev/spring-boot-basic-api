package com.tp_bank_ynpv.demo.infrastructure.driving.dto.client;

import com.tp_bank_ynpv.demo.domain.model.Account;
import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.account.AccountSummaryDTO;

import java.util.List;

public record ClientDTO(
        String id,
        String firstName,
        String lastName,
        List<AccountSummaryDTO> accounts
) {
    public static ClientDTO from(Client client, List<Account> accounts) {
        return new ClientDTO(
                client.id(),
                client.firstName(),
                client.lastName(),
                accounts.stream()
                        .map(AccountSummaryDTO::from)
                        .toList()
        );
    }
}