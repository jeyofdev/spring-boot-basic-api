package com.tp_bank_ynpv.demo.domain.port;

import com.tp_bank_ynpv.demo.domain.model.User;

import java.util.Optional;

public interface UserRepository {
    void save(User user);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}
