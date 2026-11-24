package com.tp_bank_ynpv.demo.infrastructure.driving.dto.account;

import com.tp_bank_ynpv.demo.domain.model.Account;
import com.tp_bank_ynpv.demo.domain.type.AccountTypeEnum;

import java.math.BigDecimal;

public record AccountSummaryDTO(
        String id,
        BigDecimal balance,
        AccountTypeEnum type,
        String name
) {
    public static AccountSummaryDTO from(Account account) {
        return new AccountSummaryDTO(
                account.id(),
                account.balance(),
                account.type(),
                account.name()
        );
    }
}
