package com.tp_bank_ynpv.demo.infrastructure.driving.rest;

import com.tp_bank_ynpv.demo.domain.exception.EntityNotFoundException;
import com.tp_bank_ynpv.demo.domain.model.Account;
import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.usecase.client.*;
import com.tp_bank_ynpv.demo.domain.usecase.account.AccountExistByClient;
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
@RequestMapping("/api/clients")
@Tag(name = "Clients", description = "Gestion des clients")
public class ClientController {
    private final SaveClient saveClient;
    private final ListClients listClients;
    private final ClientExists clientExists;
    private final AccountExistByClient listAccounts;
    private final FindClient findClient;
    private final UpdateClient updateClient;


    public ClientController(
            SaveClient saveClient,
            ListClients listClients,
            ClientExists clientExists,
            AccountExistByClient listAccounts,
            FindClient findClient,
            UpdateClient updateClient
    ) {
        this.saveClient = saveClient;
        this.listClients = listClients;
        this.clientExists = clientExists;
        this.listAccounts = listAccounts;
        this.findClient = findClient;
        this.updateClient = updateClient;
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

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un client")
    @ApiResponse(responseCode = "204", description = "Client modifié")
    @ApiResponse(responseCode = "400", description = "Données invalides")
    @ApiResponse(responseCode = "404", description = "Client introuvable")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void update(
            @PathVariable String id,
            @Valid @RequestBody SaveClientRequest request
    ) {
        Client client = new Client(
                id,
                request.firstName(),
                request.lastName()
        );

        boolean updated = updateClient.run(id, client);

        if (!updated) {
            throw new EntityNotFoundException(id, "Client");
        }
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

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un client par son identifiant")
    @ApiResponse(responseCode = "200", description = "Client trouvé")
    @ApiResponse(responseCode = "404", description = "Client introuvable")
    public ClientDTO findById(@PathVariable String id) {
        Client client = findClient.run(id)
                .orElseThrow(() -> new EntityNotFoundException(id, "Client"));

        List<Account> accounts = listAccounts.run(client.id());

        return ClientDTO.from(client, accounts);
    }
}
