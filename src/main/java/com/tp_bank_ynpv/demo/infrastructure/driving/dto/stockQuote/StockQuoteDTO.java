package com.tp_bank_ynpv.demo.infrastructure.driving.dto.stockQuote;

import com.tp_bank_ynpv.demo.domain.model.StockQuote;
import com.tp_bank_ynpv.demo.domain.type.Currency;
import com.tp_bank_ynpv.demo.infrastructure.driven.jpa.entity.StockQuoteEntity;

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

    public static StockQuote toDomain(StockQuoteEntity entity) {
        return new StockQuote(
                entity.getId(),
                entity.getSymbol(),
                entity.getCompany(),
                entity.getPrice(),
                entity.getCurrency(),
                entity.getChangePercent()
        );
    }

    public static StockQuoteEntity toEntity(StockQuote stockQuote) {
        return new StockQuoteEntity(
                stockQuote.id(),
                stockQuote.symbol(),
                stockQuote.company(),
                stockQuote.price(),
                stockQuote.currency(),
                stockQuote.changePercent()
        );
    }
}
