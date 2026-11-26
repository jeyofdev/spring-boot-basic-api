package com.tp_bank_ynpv.demo.domain.security;

public record AuthenticatedUser(
        String id,
        String clientId,
        String email
) {}