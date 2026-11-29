package com.tp_bank_ynpv.demo.infrastructure.config;

import com.tp_bank_ynpv.demo.domain.port.StockQuoteRepository;
import com.tp_bank_ynpv.demo.domain.usecase.stockQuote.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StockQuoteConfiguration {
    @Bean
    public SaveStockQuote saveStockQuote(
            StockQuoteRepository repository
    ) {
        return new SaveStockQuote(repository);
    }

    @Bean
    public ListStockQuote listStockQuotes(
            StockQuoteRepository repository
    ) {
        return new ListStockQuote(repository);
    }

    @Bean
    public FindStockQuote findStockQuote(
            StockQuoteRepository repository
    ) {
        return new FindStockQuote(repository);
    }

    @Bean
    public UpdateStockQuote updateStockQuote(
            StockQuoteRepository repository
    ) {
        return new UpdateStockQuote(repository);
    }

    @Bean
    public DeleteStockQuote deleteStockQuote(
            StockQuoteRepository repository
    ) {
        return new DeleteStockQuote(repository);
    }

    @Bean
    public StockQuoteExists stockQuoteExists(
            StockQuoteRepository repository
    ) {
        return new StockQuoteExists(repository);
    }
}
