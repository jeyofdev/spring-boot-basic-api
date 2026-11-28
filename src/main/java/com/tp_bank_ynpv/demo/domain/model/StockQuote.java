package com.tp_bank_ynpv.demo.domain.model;

import com.tp_bank_ynpv.demo.domain.type.Currency;

import java.math.BigDecimal;

public record StockQuote(
        String id,
        String symbol,
        String company,
        BigDecimal price,
        Currency currency,
        BigDecimal changePercent
) {
}
