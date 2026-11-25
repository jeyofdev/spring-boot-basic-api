package com.tp_bank_ynpv.demo.domain.usecase.client;

import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import org.springframework.stereotype.Component;

import java.util.List;

public class ListClients {
    private final ClientRepository clientRepository;

    public ListClients(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    public List<Client> run() {
        return clientRepository.findAll();
    }
}
