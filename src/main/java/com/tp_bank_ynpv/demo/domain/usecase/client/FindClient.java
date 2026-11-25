package com.tp_bank_ynpv.demo.domain.usecase.client;

import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

public class FindClient {
    private final ClientRepository clientRepository;

    public FindClient(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public Optional<Client> run(String id) {
        return clientRepository.findById(id);
    }
}
