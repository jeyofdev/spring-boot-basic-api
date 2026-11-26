package com.tp_bank_ynpv.demo.infrastructure.application.config;

import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import com.tp_bank_ynpv.demo.domain.port.PasswordVerifier;
import com.tp_bank_ynpv.demo.domain.port.UserRepository;
import com.tp_bank_ynpv.demo.domain.usecase.auth.LoginUser;
import com.tp_bank_ynpv.demo.domain.usecase.auth.RegisterUser;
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

    @Bean
    public RegisterUser registerUser(ClientRepository clientRepository, UserRepository userRepository) {
        return new RegisterUser(
                clientRepository,
                userRepository
        );
    }

    @Bean
    public LoginUser loginUser(
            UserRepository userRepository,
            PasswordVerifier passwordVerifier
    ) {
        return new LoginUser(userRepository, passwordVerifier);
    }

}