package com.tp_bank_ynpv.demo.domain.usecase.stockQuote;

import com.tp_bank_ynpv.demo.domain.exception.EntityNotFoundException;
import com.tp_bank_ynpv.demo.domain.port.StockQuoteRepository;

public class DeleteStockQuote {
    private final StockQuoteRepository stockQuoteRepository;


    public DeleteStockQuote(
            StockQuoteRepository stockQuoteRepository
    ) {
        this.stockQuoteRepository = stockQuoteRepository;
    }

    public boolean run(String stockQuoteId) {
        boolean deleted = stockQuoteRepository.deleteById(
                stockQuoteId
        );

        if (!deleted) {
            throw new EntityNotFoundException(stockQuoteId, "Cotation boursière");
        }

        return true;
    }
}