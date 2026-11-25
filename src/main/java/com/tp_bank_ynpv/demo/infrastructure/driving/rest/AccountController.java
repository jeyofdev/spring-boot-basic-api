package com.tp_bank_ynpv.demo.infrastructure.driving.rest;

import com.tp_bank_ynpv.demo.domain.model.Account;
import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;
import com.tp_bank_ynpv.demo.domain.usecase.account.AccountExistByClient;
import com.tp_bank_ynpv.demo.domain.usecase.account.ListAccounts;
import com.tp_bank_ynpv.demo.domain.usecase.account.SaveAccount;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.account.AccountDTO;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.account.SaveAccountRequest;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.client.ClientDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Comptes", description = "Gestion des comptes clients")
@RestController
@RequestMapping("/api")
public class AccountController {
    private final ClientRepository clientRepository;

    private final SaveAccount saveAccount;
    private final AccountExistByClient listAccountsExistByClient;
    private final ListAccounts listAccounts;

    public AccountController(
            SaveAccount saveAccount,
            AccountExistByClient listAccountsExistByClient,
            ClientRepository clientRepository,
            ListAccounts listAccounts
    ) {
        this.saveAccount = saveAccount;
        this.listAccountsExistByClient = listAccountsExistByClient;
        this.clientRepository = clientRepository;
        this.listAccounts = listAccounts;
    }

    @PostMapping("/accounts")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un compte")
    @ApiResponse(responseCode = "201", description = "Compte créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    public ResponseEntity<AccountDTO> save(
            @Valid @RequestBody SaveAccountRequest request
    ) {
        Account account = saveAccount.run(
                request.clientId(),
                request.name(),
                request.type(),
                request.balance()
        );

        Client client = clientRepository.findById(account.clientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(AccountDTO.from(account, client));
    }

    @GetMapping
    @Operation(summary = "Liste tous les comptes clients")
    @ApiResponse(responseCode = "200", description = "Liste des comptes clients")
    public List<AccountDTO> findAll() {
        List<AccountDTO> accounts = listAccounts.run()
                .stream()
                .map(account -> {
                    Client client = clientRepository.findById(account.clientId())
                            .orElseThrow(() -> new RuntimeException("Client not found"));

                    return AccountDTO.from(account, client);
                })
                .toList();

        return accounts;

    }

    @GetMapping("/clients/{clientId}/accounts")
    @Operation(summary = "Liste tous les comptes d'un client")
    @ApiResponse(responseCode = "200", description = "Liste des comptes")
    public ResponseEntity<List<AccountDTO>> findAllByClientId(
            @PathVariable String clientId
    ) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        List<AccountDTO> accounts = listAccountsExistByClient.run(clientId)
                .stream()
                .map(account -> AccountDTO.from(account, client))
                .toList();

        return ResponseEntity.ok(accounts);
    }
}