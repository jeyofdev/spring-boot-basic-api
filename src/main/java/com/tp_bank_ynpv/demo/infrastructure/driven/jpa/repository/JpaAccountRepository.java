package com.tp_bank_ynpv.demo.infrastructure.driven.jpa.repository;

import com.tp_bank_ynpv.demo.domain.model.Account;
import com.tp_bank_ynpv.demo.domain.port.AccountRepository;
import com.tp_bank_ynpv.demo.infrastructure.driven.jpa.entity.AccountEntity;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@Profile("postgres")
public class JpaAccountRepository implements AccountRepository {

    private final JpaAccountSpringRepository repository;

    public JpaAccountRepository(JpaAccountSpringRepository repository) {
        this.repository = repository;
    }

    @Override
    public Account save(Account account) {

        AccountEntity entity = toEntity(account);

        return toDomain(repository.save(entity));
    }

    @Override
    public List<Account> findAll() {
        return repository.findAll()
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public List<Account> findAllByClientId(String clientId) {

        return repository.findAllByClientId(clientId)
                .stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public boolean existsByClientId(String clientId) {
        return false;
    }

    @Override
    public boolean deleteByIdAndClientId(String accountId, String clientId) {
        return repository.findById(accountId)
                .filter(account -> account.getClientId().equals(clientId))
                .map(account -> {
                    repository.delete(account);
                    return true;
                })
                .orElse(false);
    }

    private AccountEntity toEntity(Account account) {
        return new AccountEntity(
                account.id(),
                account.clientId(),
                account.balance(),
                account.type(),
                account.name()
        );
    }

    private Account toDomain(AccountEntity entity) {
        return new Account(
                entity.getId(),
                entity.getClientId(),
                entity.getBalance(),
                entity.getType(),
                entity.getName()
        );
    }
}