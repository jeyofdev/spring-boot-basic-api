package com.tp_bank_ynpv.demo.domain.usecase.stockQuote;

import com.tp_bank_ynpv.demo.domain.model.StockQuote;
import com.tp_bank_ynpv.demo.domain.port.StockQuoteRepository;

import java.util.Optional;

public class FindStockQuote {
    private final StockQuoteRepository stockQuoteRepository;

    public FindStockQuote(StockQuoteRepository stockQuoteRepository) {
        this.stockQuoteRepository = stockQuoteRepository;
    }

    public Optional<StockQuote> run(String id) {
        return stockQuoteRepository.findById(id);
    }
}
