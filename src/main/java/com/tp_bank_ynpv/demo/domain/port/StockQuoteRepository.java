package com.tp_bank_ynpv.demo.domain.port;

import com.tp_bank_ynpv.demo.domain.model.StockQuote;

import java.util.List;
import java.util.Optional;

public interface StockQuoteRepository {
    StockQuote save(StockQuote stockQuote);

    StockQuote updateById(String id, StockQuote stockQuote);

    Optional<StockQuote> findById(String id);

    List<StockQuote> findAll();

    boolean deleteById(String id);

    boolean existsBySymbolAndCompany(String symbol, String company);

}
