package com.tp_bank_ynpv.demo.domain.exception;

public class AccountAlreadyExistsException extends RuntimeException {
    private final String conflictField;


    public AccountAlreadyExistsException(String message, String conflictField) {
       super(message);
        this.conflictField = conflictField;
    }

    public String getConflictField() {
        return conflictField;
    }
}
