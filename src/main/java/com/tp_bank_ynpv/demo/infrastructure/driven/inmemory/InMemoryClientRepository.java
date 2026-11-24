package com.tp_bank_ynpv.demo.infrastructure.driven.inmemory;

import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
@Profile("inmemory")
public class InMemoryClientRepository implements ClientRepository {
    private final Map<String, Client> clients = new HashMap<>();

    @Override
    public void save(Client client) {
        clients.put(client.id(), client);
    }

    @Override
    public Optional<Client> findById(String id) {
        return Optional.ofNullable(clients.get(id));
    }

    @Override
    public List<Client> findAll() {
        return new ArrayList<>(clients.values());
    }

    @Override
    public boolean existsById(String id) {
        return clients.containsKey(id);
    }

    @Override
    public boolean existsByFirstNameAndLastName(
            String firstName,
            String lastName
    ) {
        return clients.values().stream()
                .anyMatch(client ->
                        client.firstName().equalsIgnoreCase(firstName)
                                && client.lastName().equalsIgnoreCase(lastName)
                );
    }


}
