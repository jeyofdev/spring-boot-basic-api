package com.tp_bank_ynpv.demo.domain.exception;

public class ClientNotFoundException extends RuntimeException {
    public ClientNotFoundException(String id) {
        super("Client non trouvé avec cet " +  id);
    }
}