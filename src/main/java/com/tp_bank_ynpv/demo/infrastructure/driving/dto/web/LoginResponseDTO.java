package com.tp_bank_ynpv.demo.infrastructure.driving.dto.web;

public record LoginResponseDTO(
        String id,
        String clientId,
        String email,
        String token,
        String tokenType
) {
}
