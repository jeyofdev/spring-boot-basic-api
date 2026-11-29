package com.tp_bank_ynpv.demo.infrastructure.config;

import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import com.tp_bank_ynpv.demo.domain.port.PasswordVerifier;
import com.tp_bank_ynpv.demo.domain.port.UserRepository;
import com.tp_bank_ynpv.demo.domain.usecase.auth.LoginUser;
import com.tp_bank_ynpv.demo.domain.usecase.auth.RegisterUser;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UserConfiguration {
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