package com.tp_bank_ynpv.demo.domain.model;


import com.tp_bank_ynpv.demo.domain.type.AccountTypeEnum;

import java.math.BigDecimal;

public record Account(
        String id,
        String clientId,
        BigDecimal balance,
        AccountTypeEnum type,
        String name
) {
}

