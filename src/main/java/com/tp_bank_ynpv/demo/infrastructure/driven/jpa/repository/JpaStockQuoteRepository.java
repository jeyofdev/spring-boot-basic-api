package com.tp_bank_ynpv.demo.infrastructure.driven.jpa.repository;

import com.tp_bank_ynpv.demo.domain.exception.StockQuoteNotFoundException;
import com.tp_bank_ynpv.demo.domain.model.StockQuote;
import com.tp_bank_ynpv.demo.domain.port.StockQuoteRepository;
import com.tp_bank_ynpv.demo.infrastructure.driven.jpa.entity.StockQuoteEntity;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("postgres")
public class JpaStockQuoteRepository implements StockQuoteRepository {
    private final JpaStockQuoteSpringRepository repository;

    public JpaStockQuoteRepository(JpaStockQuoteSpringRepository repository) {
        this.repository = repository;
    }

    @Override
    public StockQuote save(StockQuote stockQuote) {
        StockQuoteEntity entity = toEntity(stockQuote);

        return toDomain(repository.save(entity));
    }

    @Override
    public StockQuote updateById(String stockQuoteId, StockQuote stockQuote) {
        return repository.findById(stockQuoteId)
                .map(entity -> {
                    StockQuoteEntity updated = new StockQuoteEntity(
                            stockQuoteId,
                            stockQuote.symbol(),
                            stockQuote.company(),
                            stockQuote.price(),
                            stockQuote.currency(),
                            stockQuote.changePercent()
                    );

                    StockQuoteEntity saved = repository.save(updated);

                    return new StockQuote(
                            saved.getId(),
                            saved.getSymbol(),
                            saved.getCompany(),
                            saved.getPrice(),
                            saved.getCurrency(),
                            saved.getChangePercent()
                    );
                })
                .orElseThrow(() -> new StockQuoteNotFoundException(stockQuoteId));
    }

    @Override
    public List<StockQuote> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Optional<StockQuote> findById(String StockQuoteId) {
        return repository.findById(StockQuoteId)
                .map(this::toDomain);
    }

    @Override
    public boolean deleteById(String StockQuoteId) {
        Optional<StockQuoteEntity> entity = repository.findById(StockQuoteId);

        if (entity.isEmpty()) {
            return false;
        }

        repository.delete(entity.get());

        return true;
    }



    private StockQuoteEntity toEntity(StockQuote stockQuote) {
        return new StockQuoteEntity(
                stockQuote.id(),
                stockQuote.symbol(),
                stockQuote.company(),
                stockQuote.price(),
                stockQuote.currency(),
                stockQuote.changePercent()
        );
    }

    private StockQuote toDomain(StockQuoteEntity entity) {
        return new StockQuote(
                entity.getId(),
                entity.getSymbol(),
                entity.getCompany(),
                entity.getPrice(),
                entity.getCurrency(),
                entity.getChangePercent()
        );
    }


}
