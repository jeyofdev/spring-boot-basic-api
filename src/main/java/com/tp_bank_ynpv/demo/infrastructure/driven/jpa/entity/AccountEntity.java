package com.tp_bank_ynpv.demo.infrastructure.driven.jpa.entity;

import com.tp_bank_ynpv.demo.domain.type.AccountTypeEnum;
import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
public class AccountEntity {

    @Id
    @Column(name = "id", length = 26, nullable = false)
    private String id;

    @Column(name = "client_id", length = 26, nullable = false)
    private String clientId;

    @Column(name = "balance", precision = 19, scale = 2, nullable = false)
    private BigDecimal balance;

    @Enumerated(EnumType.STRING)
    @Column(name = "account_type", length = 30, nullable = false)
    private AccountTypeEnum type;

    @Column(name = "name", length = 100, nullable = false)
    private String name;

    public AccountEntity() {
    }

    public AccountEntity(
            String id,
            String clientId,
            BigDecimal balance,
            AccountTypeEnum type,
            String name
    ) {
        this.id = id;
        this.clientId = clientId;
        this.balance = balance;
        this.type = type;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public AccountTypeEnum getType() {
        return type;
    }

    public void setType(AccountTypeEnum type) {
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
