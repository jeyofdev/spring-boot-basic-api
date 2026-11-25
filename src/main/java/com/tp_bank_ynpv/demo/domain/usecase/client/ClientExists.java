package com.tp_bank_ynpv.demo.domain.usecase.client;

import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import org.springframework.stereotype.Component;

public class ClientExists {
    private final ClientRepository clientRepository;

    public ClientExists(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public boolean run(String id) {
        return clientRepository.existsById(id);
    }
}
