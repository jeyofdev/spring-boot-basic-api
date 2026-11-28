package com.tp_bank_ynpv.demo.infrastructure.driving.dto.stockQuote;

import com.tp_bank_ynpv.demo.domain.model.StockQuote;
import com.tp_bank_ynpv.demo.domain.type.Currency;

import java.math.BigDecimal;

public record StockQuoteDTO(
    String id,
    String symbol,
    String company,
    BigDecimal price,
    Currency currency,
    BigDecimal changePercent) {

    public static StockQuoteDTO from(StockQuote stockQuote) {
        return new StockQuoteDTO(
                stockQuote.id(),
                stockQuote.symbol(),
                stockQuote.company(),
                stockQuote.price(),
                stockQuote.currency(),
                stockQuote.changePercent()

        );
    }
}
