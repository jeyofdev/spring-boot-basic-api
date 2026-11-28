package com.tp_bank_ynpv.demo.domain.usecase.stockQuote;

import com.tp_bank_ynpv.demo.domain.model.StockQuote;
import com.tp_bank_ynpv.demo.domain.port.StockQuoteRepository;

import java.util.List;

public class ListStockQuote {
    private final StockQuoteRepository stockQuoteRepository;

    public ListStockQuote(StockQuoteRepository stockQuoteRepository) {
        this.stockQuoteRepository = stockQuoteRepository;
    }

    public List<StockQuote> run() {
        return stockQuoteRepository.findAll();
    }
}
