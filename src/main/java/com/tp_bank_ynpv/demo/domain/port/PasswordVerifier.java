package com.tp_bank_ynpv.demo.domain.port;

public interface PasswordVerifier {
    boolean matches(String rawPassword, String encodedPassword);
}
