package com.tp_bank_ynpv.demo.domain.usecase.account;

import com.github.f4b6a3.ulid.UlidCreator;
import com.tp_bank_ynpv.demo.domain.exception.EntityAlreadyExistsException;
import com.tp_bank_ynpv.demo.domain.exception.EntityNotFoundException;
import com.tp_bank_ynpv.demo.domain.model.Account;
import com.tp_bank_ynpv.demo.domain.port.AccountRepository;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import com.tp_bank_ynpv.demo.domain.type.AccountTypeEnum;

import java.math.BigDecimal;

public class SaveAccount {

    private final AccountRepository accountRepository;
    private final ClientRepository clientRepository;

    public SaveAccount(
            AccountRepository accountRepository,
            ClientRepository clientRepository
    ) {
        this.accountRepository = accountRepository;
        this.clientRepository = clientRepository;
    }

    public Account run(
            String clientId,
            String name,
            AccountTypeEnum type,
            BigDecimal balance
    ) {
        if (!clientRepository.existsById(clientId)) {
            throw new EntityNotFoundException(clientId, "Client");
        }

        if (accountRepository.existsByClientId(clientId)) {
            throw new EntityAlreadyExistsException(
                    "Ce compte existe déjà",
                    "type"
            );
        }

        Account account = new Account(
                UlidCreator.getUlid().toString(),
                clientId,
                balance,
                type,
                name
        );

        return accountRepository.save(account);
    }
}