package com.tp_bank_ynpv.demo.domain.port;

import com.tp_bank_ynpv.demo.domain.model.Client;

import java.util.List;
import java.util.Optional;

public interface ClientRepository {
    void save(Client client);

    boolean updateById(String id, Client client);

    Optional<Client> findById(String id);

    List<Client> findAll();

    boolean existsById(String id);

    boolean existsByFirstNameAndLastName(String firstName, String lastName);

}
