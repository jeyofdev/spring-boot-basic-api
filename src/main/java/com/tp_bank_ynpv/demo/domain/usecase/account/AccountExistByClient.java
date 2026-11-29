package com.tp_bank_ynpv.demo.domain.usecase.account;

import com.tp_bank_ynpv.demo.domain.exception.EntityNotFoundException;
import com.tp_bank_ynpv.demo.domain.model.Account;
import com.tp_bank_ynpv.demo.domain.port.AccountRepository;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;

import java.util.List;

public class AccountExistByClient {
    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;

    public AccountExistByClient(
            AccountRepository accountRepository,
            ClientRepository clientRepository
    ) {
        this.accountRepository = accountRepository;
        this.clientRepository = clientRepository;
    }

    public List<Account> run(String clientId) {

        if (!clientRepository.existsById(clientId)) {
            throw new EntityNotFoundException(clientId, "Client");
        }

        return accountRepository.findAllByClientId(clientId);
    }
}