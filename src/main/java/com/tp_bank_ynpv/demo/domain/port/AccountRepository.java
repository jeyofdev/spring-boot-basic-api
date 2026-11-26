package com.tp_bank_ynpv.demo.domain.port;

import com.tp_bank_ynpv.demo.domain.model.Account;
import com.tp_bank_ynpv.demo.domain.model.Client;

import java.util.List;

public interface AccountRepository {
    Account save(Account account);

    List<Account> findAll();

    List<Account> findAllByClientId(String clientId);

    boolean existsByClientId(String clientId);

    boolean deleteByIdAndClientId(String accountId, String clientId);
}
