package com.tp_bank_ynpv.demo.domain.usecase.account;

import com.tp_bank_ynpv.demo.domain.exception.AccountNotFoundException;
import com.tp_bank_ynpv.demo.domain.exception.ClientNotFoundException;
import com.tp_bank_ynpv.demo.domain.port.AccountRepository;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;

public class DeleteAccountByClient {
    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;

    public DeleteAccountByClient(
            AccountRepository accountRepository,
            ClientRepository clientRepository
    ) {
        this.accountRepository = accountRepository;
        this.clientRepository = clientRepository;
    }

    public void run(String clientId, String accountId) {

        if (!clientRepository.existsById(clientId)) {
            throw new ClientNotFoundException(clientId);
        }

        boolean deleted = accountRepository.deleteByIdAndClientId(
                accountId,
                clientId
        );

        if (!deleted) {
            throw new AccountNotFoundException(accountId);
        }
    }
}