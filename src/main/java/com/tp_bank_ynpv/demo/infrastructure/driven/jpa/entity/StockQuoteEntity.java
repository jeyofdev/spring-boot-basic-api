package com.tp_bank_ynpv.demo.infrastructure.driven.jpa.entity;

import com.tp_bank_ynpv.demo.domain.type.Currency;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "stock_quote")
public class StockQuoteEntity {
    @Id
    @Column(name = "id", length = 26, nullable = false)
    private String id;

    @Column(name = "symbol", length = 20, nullable = false)
    private String symbol;

    @Column(name = "company", length = 150, nullable = false)
    private String company;

    @Column(name = "price", precision = 15, scale = 4, nullable = false)
    private BigDecimal price;

    @Enumerated(EnumType.STRING)
    @Column(name = "currency", length = 3, nullable = false)
    private Currency currency;

    @Column(name = "change_percent", precision = 8, scale = 4)
    private BigDecimal changePercent;

    public StockQuoteEntity() {
    }

    public StockQuoteEntity(String id, String symbol, String company, BigDecimal price, Currency currency, BigDecimal changePercent) {
        this.id = id;
        this.symbol = symbol;
        this.company = company;
        this.price = price;
        this.currency = currency;
        this.changePercent = changePercent;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSymbol() {
        return symbol;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public BigDecimal getChangePercent() {
        return changePercent;
    }

    public void setChangePercent(BigDecimal changePercent) {
        this.changePercent = changePercent;
    }
}
