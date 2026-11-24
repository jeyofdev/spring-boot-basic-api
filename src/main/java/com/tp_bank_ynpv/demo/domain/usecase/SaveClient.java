package com.tp_bank_ynpv.demo.domain.usecase;

import com.tp_bank_ynpv.demo.domain.ClientAlreadyExistsException;
import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;

public class SaveClient {
    private final ClientRepository clientRepository;

    public SaveClient(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Client execute(String firstName, String lastName) {
        Client client = Client.save(firstName, lastName);

        if (clientRepository.existsByFirstNameAndLastName(
                client.firstName(),
                client.lastName()
        )) {
            throw new ClientAlreadyExistsException(
                    "Ce client existe déjà"
            );
        }

        clientRepository.save(client);

        return client;
    }
}
