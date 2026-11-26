package com.tp_bank_ynpv.demo.domain.port;

public interface TokenVerifier {
    boolean isValid(String token);

    String getUserId(String token);

    String getEmail(String token);

    String getClientId(String token);
}
