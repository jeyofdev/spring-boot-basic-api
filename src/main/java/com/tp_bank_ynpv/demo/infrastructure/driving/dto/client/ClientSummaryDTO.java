package com.tp_bank_ynpv.demo.infrastructure.driving.dto.client;

import com.tp_bank_ynpv.demo.domain.model.Client;

public record ClientSummaryDTO(
        String id,
        String firstName,
        String lastName
) {
    public static ClientSummaryDTO from(Client client) {
        return new ClientSummaryDTO(
                client.id(),
                client.firstName(),
                client.lastName()
        );
    }
}