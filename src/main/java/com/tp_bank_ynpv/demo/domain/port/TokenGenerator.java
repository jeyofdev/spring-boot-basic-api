package com.tp_bank_ynpv.demo.domain.port;

public interface TokenGenerator {
    String generateToken(String userId, String email, String clientId);
}
