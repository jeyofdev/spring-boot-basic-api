package com.tp_bank_ynpv.demo.domain.usecase.stockQuote;

import com.tp_bank_ynpv.demo.domain.port.StockQuoteRepository;

public class StockQuoteExists {
    private final StockQuoteRepository stockQuoteRepository;

    public StockQuoteExists(StockQuoteRepository stockQuoteRepository) {
        this.stockQuoteRepository = stockQuoteRepository;
    }

    public boolean run(String symbol, String company) {
        return stockQuoteRepository.existsBySymbolAndCompany(symbol, company);
    }
}
