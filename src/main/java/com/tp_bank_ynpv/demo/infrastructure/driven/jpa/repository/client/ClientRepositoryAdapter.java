package com.tp_bank_ynpv.demo.infrastructure.driven.jpa.repository.client;

import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import com.tp_bank_ynpv.demo.infrastructure.driven.jpa.entity.ClientEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ClientRepositoryAdapter implements ClientRepository {

    private final JpaClientSpringRepository jpaClientSpringRepository;

    public ClientRepositoryAdapter(
            JpaClientSpringRepository jpaClientSpringRepository
    ) {
        this.jpaClientSpringRepository = jpaClientSpringRepository;
    }

    @Override
    public void save(Client client) {
        ClientEntity entity = new ClientEntity(
                client.id(),
                client.firstName(),
                client.lastName()
        );

        jpaClientSpringRepository.save(entity);
    }

    @Override
    public boolean updateById(String id, Client client) {
        return jpaClientSpringRepository.findById(id)
                .map(entity -> {
                    ClientEntity updated = new ClientEntity(
                            id,
                            client.firstName(),
                            client.lastName()
                    );

                    jpaClientSpringRepository.save(updated);
                    return true;
                })
                .orElse(false);
    }

    @Override
    public Optional<Client> findById(String id) {
        return jpaClientSpringRepository.findById(id)
                .map(entity -> new Client(
                        entity.getId(),
                        entity.getFirstName(),
                        entity.getLastName()
                ));
    }

    @Override
    public List<Client> findAll() {
        return jpaClientSpringRepository.findAll()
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
        return jpaClientSpringRepository.existsById(id);
    }

    @Override
    public boolean existsByFirstNameAndLastName(
            String firstName,
            String lastName
    ) {
        return jpaClientSpringRepository
                .existsByFirstNameAndLastName(firstName, lastName);
    }
}