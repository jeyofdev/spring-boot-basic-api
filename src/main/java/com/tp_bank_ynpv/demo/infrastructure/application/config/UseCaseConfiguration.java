package com.tp_bank_ynpv.demo.infrastructure.application.config;

import com.tp_bank_ynpv.demo.domain.port.AccountRepository;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import com.tp_bank_ynpv.demo.domain.usecase.account.AccountExistByClient;
import com.tp_bank_ynpv.demo.domain.usecase.account.ListAccounts;
import com.tp_bank_ynpv.demo.domain.usecase.account.SaveAccount;
import com.tp_bank_ynpv.demo.domain.usecase.client.ClientExists;
import com.tp_bank_ynpv.demo.domain.usecase.client.FindClient;
import com.tp_bank_ynpv.demo.domain.usecase.client.ListClients;
import com.tp_bank_ynpv.demo.domain.usecase.client.SaveClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfiguration {
    @Bean
    SaveClient saveClient(ClientRepository clientRepository) {
        return new SaveClient(clientRepository);
    }

    @Bean
    ListClients listClients(ClientRepository clientRepository) {
        return new ListClients(clientRepository);
    }

    @Bean
    ClientExists clientExists(ClientRepository clientRepository) {
        return new ClientExists(clientRepository);
    }

    @Bean
    FindClient findClient(ClientRepository clientRepository) {
        return new FindClient(clientRepository);
    }
}