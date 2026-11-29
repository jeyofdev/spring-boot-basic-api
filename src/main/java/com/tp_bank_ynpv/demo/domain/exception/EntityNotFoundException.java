package com.tp_bank_ynpv.demo.domain.exception;

public class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String id, String entity) {
        super(entity + " non trouvé avec cet: " + id);
    }
}