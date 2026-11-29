package com.tp_bank_ynpv.demo.infrastructure.driven.jpa.repository.stockQuote;

import com.tp_bank_ynpv.demo.infrastructure.driven.jpa.entity.StockQuoteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaStockQuoteSpringRepository extends JpaRepository<StockQuoteEntity, String> {
    boolean existsBySymbolAndCompany(String symbol, String company);
}
