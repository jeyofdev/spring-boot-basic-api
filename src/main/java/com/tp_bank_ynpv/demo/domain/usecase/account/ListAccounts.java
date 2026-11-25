package com.tp_bank_ynpv.demo.domain.usecase.account;

import com.tp_bank_ynpv.demo.domain.model.Account;
import com.tp_bank_ynpv.demo.domain.port.AccountRepository;
import org.springframework.stereotype.Component;

import java.util.List;

public class ListAccounts {
    private final AccountRepository accountRepository;

    public ListAccounts(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public List<Account> run() {
        return accountRepository.findAll();
    }
}
