package com.tp_bank_ynpv.demo.domain.exception;

public class StockQuoteAlreadyExistsException extends RuntimeException {
    private final String conflictField;


    public StockQuoteAlreadyExistsException(String message, String conflictField) {
       super(message);
        this.conflictField = conflictField;
    }

    public String getConflictField() {
        return conflictField;
    }
}
