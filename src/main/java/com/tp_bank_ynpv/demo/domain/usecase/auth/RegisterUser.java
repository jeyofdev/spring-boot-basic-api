package com.tp_bank_ynpv.demo.domain.usecase.auth;

import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.model.User;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import com.tp_bank_ynpv.demo.domain.port.UserRepository;

public class RegisterUser {
    private final ClientRepository clientRepository;
    private final UserRepository userRepository;

    public RegisterUser(
            ClientRepository clientRepository,
            UserRepository userRepository
    ) {
        this.clientRepository = clientRepository;
        this.userRepository = userRepository;
    }

    public User run(
            String firstName,
            String lastName,
            String email,
            String passwordHash
    ) {
        String normalizedEmail = email.trim().toLowerCase();

        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException("Email already exists");
        }

        Client client = Client.save(firstName, lastName);

        clientRepository.save(client);

        User user = User.register(
                client.id(),
                normalizedEmail,
                passwordHash
        );

        userRepository.save(user);

        return user;
    }

}
