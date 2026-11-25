package com.tp_bank_ynpv.demo.domain.usecase.client;

import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;

public class UpdateClient {
    private final ClientRepository clientRepository;

    public UpdateClient(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public boolean run(String id, Client client) {
        if (!clientRepository.existsById(id)) {
            return false;
        }

        clientRepository.updateById(id, client);

        return true;
    }
}
