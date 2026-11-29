package com.tp_bank_ynpv.demo.domain.usecase.stockQuote;

import com.github.f4b6a3.ulid.UlidCreator;
import com.tp_bank_ynpv.demo.domain.exception.EntityAlreadyExistsException;
import com.tp_bank_ynpv.demo.domain.model.StockQuote;
import com.tp_bank_ynpv.demo.domain.port.StockQuoteRepository;
import com.tp_bank_ynpv.demo.domain.type.Currency;

import java.math.BigDecimal;

public class SaveStockQuote {

    private final StockQuoteRepository stockQuoteRepository;

    public SaveStockQuote(StockQuoteRepository stockQuoteRepository) {
        this.stockQuoteRepository = stockQuoteRepository;
    }

    public StockQuote run(
            String symbol,
            String company,
            BigDecimal price,
            Currency currency,
            BigDecimal changePercent
    ) {
        StockQuote stockQuote = new StockQuote(
                UlidCreator.getUlid().toString(),
                symbol,
                company,
                price,
                currency,
                changePercent
        );

        if (stockQuoteRepository.existsBySymbolAndCompany(
                stockQuote.symbol(),
                stockQuote.company()
        )) {
            throw new EntityAlreadyExistsException(
                    "Cet cotation boursière existe déjà",
                    "symbol"
            );
        }

        stockQuoteRepository.save(stockQuote);

        return stockQuote;
    }
}
