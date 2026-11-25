package com.tp_bank_ynpv.demo.domain.usecase.client;

import com.tp_bank_ynpv.demo.domain.exception.ClientAlreadyExistsException;
import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import org.springframework.stereotype.Component;

public class SaveClient {
    private final ClientRepository clientRepository;

    public SaveClient(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client run(String firstName, String lastName) {
        Client client = Client.save(firstName, lastName);

        if (clientRepository.existsByFirstNameAndLastName(
                client.firstName(),
                client.lastName()
        )) {
            throw new ClientAlreadyExistsException(
                    "Ce client existe déjà",
                    "firstName"
            );
        }

        clientRepository.save(client);

        return client;
    }
}
