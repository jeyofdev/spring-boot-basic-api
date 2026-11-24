package com.tp_bank_ynpv.demo.domain.port;

import com.tp_bank_ynpv.demo.domain.model.Account;

import java.util.List;

public interface AccountRepository {
    Account save(Account account);

    List<Account> findAllByClientId(String clientId);

    boolean existsByClientId(String clientId);
}
