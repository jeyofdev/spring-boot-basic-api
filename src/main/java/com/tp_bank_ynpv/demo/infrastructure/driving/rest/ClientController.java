package com.tp_bank_ynpv.demo.infrastructure.driving.rest;

import com.tp_bank_ynpv.demo.domain.model.Account;
import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.usecase.client.ClientExists;
import com.tp_bank_ynpv.demo.domain.usecase.account.ListAccounts;
import com.tp_bank_ynpv.demo.domain.usecase.client.ListClients;
import com.tp_bank_ynpv.demo.domain.usecase.client.SaveClient;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.client.ClientDTO;
import com.tp_bank_ynpv.demo.infrastructure.driving.dto.client.SaveClientRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
@Tag(name = "Clients", description = "Gestion des clients")
public class ClientController {
    private final SaveClient saveClient;
    private final ListClients listClients;
    private final ClientExists clientExists;
    private final ListAccounts listAccounts;

    public ClientController(
            SaveClient saveClient,
            ListClients listClients,
            ClientExists clientExists,
            ListAccounts listAccounts
    ) {
        this.saveClient = saveClient;
        this.listClients = listClients;
        this.clientExists = clientExists;
        this.listAccounts = listAccounts;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer un client")
    @ApiResponse(responseCode = "201", description = "Client créé")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "409", description = "Client existe déjà")
    public ClientDTO save(@Valid @RequestBody SaveClientRequest request) {
        Client client = saveClient.run(
                request.firstName(),
                request.lastName()
        );

        return toDTO(client);
    }

    @GetMapping
    @Operation(summary = "Liste tous les clients")
    @ApiResponse(responseCode = "200", description = "Liste des clients")
    public List<ClientDTO> findAll() {
        List<ClientDTO> clients = listClients.run()
                .stream()
                .map(client -> {
                    List<Account> accounts = listAccounts.run(client.id());

                    return ClientDTO.from(client, accounts);
                })
                .toList();

        return clients;

    }

    @GetMapping("/{id}/exists")
    @Operation(summary = "Vérifier qu'un client existe")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    public boolean exists(@PathVariable String id) {
        return clientExists.run(id);
    }

    private ClientDTO toDTO(Client client) {
        return new ClientDTO(
                client.id(),
                client.firstName(),
                client.lastName(),
                List.of()
        );
    }
}
