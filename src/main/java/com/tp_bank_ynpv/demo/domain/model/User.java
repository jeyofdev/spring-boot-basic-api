package com.tp_bank_ynpv.demo.domain.model;

import com.github.f4b6a3.ulid.UlidCreator;

public record User(
        String id,
        String clientId,
        String email,
        String passwordHash
) {

    public User {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("User ID cannot be empty");
        }

        if (clientId == null || clientId.isBlank()) {
            throw new IllegalArgumentException("Client ID cannot be empty");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }

        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("Password cannot be empty");
        }

        email = email.trim().toLowerCase();
    }

    public static User register(
            String clientId,
            String email,
            String passwordHash
    ) {
        return new User(
                UlidCreator.getUlid().toString(),
                clientId,
                email,
                passwordHash
        );
    }
}