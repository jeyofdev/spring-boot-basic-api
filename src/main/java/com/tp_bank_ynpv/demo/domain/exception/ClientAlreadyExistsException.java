package com.tp_bank_ynpv.demo.domain.exception;

public class ClientAlreadyExistsException extends RuntimeException {
    private final String conflictField;


    public ClientAlreadyExistsException(String message, String conflictField) {
       super(message);
        this.conflictField = conflictField;
    }

    public String getConflictField() {
        return conflictField;
    }
}
