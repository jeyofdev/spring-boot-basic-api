package com.tp_bank_ynpv.demo.domain.exception;

public class StockQuoteNotFoundException extends RuntimeException {

    public StockQuoteNotFoundException(String id) {
        super("Cotation boursière introuvable : " + id);
    }
}
