package com.tp_bank_ynpv.demo.infrastructure.driving.rest;


import com.tp_bank_ynpv.demo.domain.exception.StockQuoteNotFoundException;
import com.tp_bank_ynpv.demo.domain.model.StockQuote;
import com.tp_bank_ynpv.demo.domain.usecase.stockQuote.*;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.stockQuote.SaveStockQuoteRequest;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.stockQuote.StockQuoteDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-quotes")
@Tag(name = "Stock Quotes", description = "Gestion des cours de bourse")
public class StockQuoteController {
    private final SaveStockQuote saveStockQuote;
    private final ListStockQuote listStockQuotes;
    private final FindStockQuote findStockQuote;
    private final UpdateStockQuote updateStockQuote;
    private final DeleteStockQuote deleteStockQuote;

    public StockQuoteController(SaveStockQuote saveStockQuote, ListStockQuote listStockQuotes, FindStockQuote findStockQuote, UpdateStockQuote updateStockQuote, DeleteStockQuote deleteStockQuote) {
        this.saveStockQuote = saveStockQuote;
        this.listStockQuotes = listStockQuotes;
        this.findStockQuote = findStockQuote;
        this.updateStockQuote = updateStockQuote;
        this.deleteStockQuote = deleteStockQuote;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une cotation boursière")
    @ApiResponse(responseCode = "201", description = "Cotation créée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    public StockQuoteDTO save(
            @Valid @RequestBody SaveStockQuoteRequest request
    ) {
        StockQuote stockQuote = saveStockQuote.run(
                request.symbol(),
                request.company(),
                request.price(),
                request.currency(),
                request.changePercent()
        );

        return toDTO(stockQuote);
    }

    @GetMapping
    @Operation(summary = "Lister toutes les cotations boursières")
    @ApiResponse(responseCode = "200", description = "Liste des cotations")
    public List<StockQuoteDTO> findAll() {
        return listStockQuotes.run()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une cotation par son identifiant")
    @ApiResponse(responseCode = "200", description = "Cotation trouvée")
    @ApiResponse(responseCode = "404", description = "Cotation introuvable")
    public StockQuoteDTO findById(@PathVariable String id) {
        StockQuote stockQuote = findStockQuote.run(id)
                .orElseThrow(() -> new StockQuoteNotFoundException(id));

        return toDTO(stockQuote);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Modifier une cotation boursière")
    @ApiResponse(responseCode = "204", description = "Cotation modifiée")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Cotation introuvable")
    public StockQuoteDTO update(
            @PathVariable String id,
            @Valid @RequestBody SaveStockQuoteRequest request
    ) {
        StockQuote stockQuote = new StockQuote(
                id,
                request.symbol(),
                request.company(),
                request.price(),
                request.currency(),
                request.changePercent()
        );

        updateStockQuote.run(id, stockQuote);

        return toDTO(stockQuote);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer une cotation boursière")
    @ApiResponse(responseCode = "204", description = "Cotation supprimée")
    @ApiResponse(responseCode = "404", description = "Cotation introuvable")
    public void delete(@PathVariable String id) {
        boolean deleted = deleteStockQuote.run(id);

        if (!deleted) {
            throw new StockQuoteNotFoundException(id);
        }
    }

    private StockQuoteDTO toDTO(StockQuote stockQuote) {
        return new StockQuoteDTO(
                stockQuote.id(),
                stockQuote.symbol(),
                stockQuote.company(),
                stockQuote.price(),
                stockQuote.currency(),
                stockQuote.changePercent()
        );
    }
}
