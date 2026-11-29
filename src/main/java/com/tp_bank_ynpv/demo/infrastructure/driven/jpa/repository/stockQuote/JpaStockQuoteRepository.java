package com.tp_bank_ynpv.demo.infrastructure.driven.jpa.repository.stockQuote;

import com.tp_bank_ynpv.demo.domain.exception.EntityNotFoundException;
import com.tp_bank_ynpv.demo.domain.model.StockQuote;
import com.tp_bank_ynpv.demo.domain.port.StockQuoteRepository;
import com.tp_bank_ynpv.demo.infrastructure.driven.jpa.entity.StockQuoteEntity;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.stockQuote.StockQuoteDTO;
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
        StockQuoteEntity entity = StockQuoteDTO.toEntity(stockQuote);

        return StockQuoteDTO.toDomain(repository.save(entity));
    }

    @Override
    public StockQuote updateById(String stockQuoteId, StockQuote stockQuote) {
        return repository.findById(stockQuoteId)
                .map(entity -> {
                    StockQuoteEntity updated = StockQuoteDTO.toEntity(
                            new StockQuote(
                                    stockQuoteId,
                                    stockQuote.symbol(),
                                    stockQuote.company(),
                                    stockQuote.price(),
                                    stockQuote.currency(),
                                    stockQuote.changePercent()
                            )
                    );

                    return StockQuoteDTO.toDomain(repository.save(updated));
                })
                .orElseThrow(() -> new EntityNotFoundException(stockQuoteId, "Cotation boursière"));
    }

    @Override
    public List<StockQuote> findAll() {
        return repository.findAll()
                .stream()
                .map(StockQuoteDTO::toDomain)
                .toList();
    }

    @Override
    public Optional<StockQuote> findById(String stockQuoteId) {
        return repository.findById(stockQuoteId)
                .map(StockQuoteDTO::toDomain);
    }

    @Override
    public boolean deleteById(String stockQuoteId) {
        Optional<StockQuoteEntity> entity = repository.findById(stockQuoteId);

        if (entity.isEmpty()) {
            return false;
        }

        repository.delete(entity.get());

        return true;
    }

    @Override
    public boolean existsBySymbolAndCompany(String symbol, String company) {
        return repository.existsBySymbolAndCompany(symbol, company);
    }
}