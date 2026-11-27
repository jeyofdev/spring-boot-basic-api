package com.tp_bank_ynpv.demo.infrastructure.driven.security;

public record AuthenticatedUser(
        String id,
        String clientId,
        String email
) {}