package com.tp_bank_ynpv.demo.domain.usecase.client;

import com.tp_bank_ynpv.demo.domain.exception.EntityAlreadyExistsException;
import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;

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
            throw new EntityAlreadyExistsException(
                    "Ce client existe déjà",
                    "firstName"
            );
        }

        clientRepository.save(client);

        return client;
    }
}
