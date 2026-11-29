package com.tp_bank_ynpv.demo.infrastructure.driven.jpa.repository.client;

import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import com.tp_bank_ynpv.demo.infrastructure.driven.jpa.entity.ClientEntity;

import java.util.List;
import java.util.Optional;

public class ClientRepositoryAdapter implements ClientRepository {

    private final JpaClientRepository jpaClientRepository;

    public ClientRepositoryAdapter(
            JpaClientRepository jpaClientRepository
    ) {
        this.jpaClientRepository = jpaClientRepository;
    }

    @Override
    public void save(Client client) {
        ClientEntity entity = new ClientEntity(
                client.id(),
                client.firstName(),
                client.lastName()
        );

        jpaClientRepository.save(entity);
    }

    @Override
    public boolean updateById(String id, Client client) {
        return jpaClientRepository.findById(id)
                .map(entity -> {
                    ClientEntity updated = new ClientEntity(
                            id,
                            client.firstName(),
                            client.lastName()
                    );

                    jpaClientRepository.save(updated);
                    return true;
                })
                .orElse(false);
    }

    @Override
    public Optional<Client> findById(String id) {
        return jpaClientRepository.findById(id)
                .map(entity -> new Client(
                        entity.getId(),
                        entity.getFirstName(),
                        entity.getLastName()
                ));
    }

    @Override
    public List<Client> findAll() {
        return jpaClientRepository.findAll()
                .stream()
                .map(entity -> new Client(
                        entity.getId(),
                        entity.getFirstName(),
                        entity.getLastName()
                ))
                .toList();
    }

    @Override
    public boolean existsById(String id) {
        return jpaClientRepository.existsById(id);
    }

    @Override
    public boolean existsByFirstNameAndLastName(
            String firstName,
            String lastName
    ) {
        return jpaClientRepository
                .existsByFirstNameAndLastName(firstName, lastName);
    }
}