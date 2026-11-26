package com.tp_bank_ynpv.demo.infrastructure.config;

import com.tp_bank_ynpv.demo.domain.port.AccountRepository;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import com.tp_bank_ynpv.demo.domain.usecase.account.AccountExistByClient;
import com.tp_bank_ynpv.demo.domain.usecase.account.DeleteAccountByClient;
import com.tp_bank_ynpv.demo.domain.usecase.account.ListAccounts;
import com.tp_bank_ynpv.demo.domain.usecase.account.SaveAccount;
import com.tp_bank_ynpv.demo.domain.usecase.client.UpdateClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AccountConfiguration {

    @Bean
    public SaveAccount saveAccount(
            AccountRepository accountRepository,
            ClientRepository clientRepository

    ) {
        return new SaveAccount(accountRepository, clientRepository);
    }

    @Bean
    public UpdateClient updateClient(ClientRepository clientRepository) {
        return new UpdateClient(clientRepository);
    }

    @Bean
    public ListAccounts listAccounts(AccountRepository accountRepository) {
        return new ListAccounts(accountRepository);
    }

    @Bean
    public AccountExistByClient accountsExistByClient(
            AccountRepository accountRepository,
            ClientRepository clientRepository
    ) {
        return new AccountExistByClient(accountRepository, clientRepository);
    }

    @Bean
    public DeleteAccountByClient deleteAccountByClient(
            AccountRepository accountRepository,
            ClientRepository clientRepository
    ) {
        return new DeleteAccountByClient(accountRepository, clientRepository);
    }
}
