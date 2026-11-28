package com.tp_bank_ynpv.demo.domain.usecase.stockQuote;

import com.tp_bank_ynpv.demo.domain.model.StockQuote;
import com.tp_bank_ynpv.demo.domain.port.StockQuoteRepository;

public class UpdateStockQuote {
    private final StockQuoteRepository stockQuoteRepository;

    public UpdateStockQuote(StockQuoteRepository stockQuoteRepository) {
        this.stockQuoteRepository = stockQuoteRepository;
    }

    public StockQuote run(String id, StockQuote stockQuote) {
        StockQuote updated = stockQuoteRepository.updateById(id, stockQuote);

        return updated;
    }
}
