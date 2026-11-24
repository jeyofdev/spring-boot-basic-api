package com.tp_bank_ynpv.demo.domain.model;

import com.github.f4b6a3.ulid.UlidCreator;

public record Client(
        String id,
        String firstName,
        String lastName
) {
    public Client {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Client ID cannot be empty");
        }

        if (firstName == null || firstName.isBlank()) {
            throw new IllegalArgumentException("First name cannot be empty");
        }

        if (lastName == null || lastName.isBlank()) {
            throw new IllegalArgumentException("Last name cannot be empty");
        }

        firstName = firstName.trim();
        lastName = lastName.trim();
    }

    public static Client save(
            String firstName,
            String lastName
    ) {
        return new Client(
                UlidCreator.getUlid().toString(),
                firstName,
                lastName
        );
    }
}
