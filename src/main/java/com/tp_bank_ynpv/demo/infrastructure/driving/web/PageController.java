package com.tp_bank_ynpv.demo.infrastructure.driving.web;

import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.usecase.account.AccountExistByClient;
import com.tp_bank_ynpv.demo.domain.usecase.account.ListAccounts;
import com.tp_bank_ynpv.demo.domain.usecase.client.FindClient;
import com.tp_bank_ynpv.demo.domain.usecase.client.ListClients;
import com.tp_bank_ynpv.demo.domain.usecase.client.SaveClient;
import com.tp_bank_ynpv.demo.domain.usecase.client.UpdateClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PageController {
    private final ListClients listClients;
    private final SaveClient saveClient;
    private final FindClient findClient;
    private final AccountExistByClient listAccountsExistByClient;
    private final ListAccounts listAccounts;
    private final UpdateClient updateClient;

    public PageController(
            ListClients listClients,
            SaveClient saveClient,
            FindClient findClient,
            AccountExistByClient listAccountsExistByClient,
            ListAccounts listAccounts,
            UpdateClient updateClient
    ) {
        this.listClients = listClients;
        this.saveClient = saveClient;
        this.findClient = findClient;
        this.listAccountsExistByClient = listAccountsExistByClient;
        this.listAccounts =  listAccounts;
        this.updateClient = updateClient;
    }


    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("clients", listClients.run());
        return "index";
    }

    @GetMapping("/clients")
    public String clientList() {
        return "clients/index";
    }

    @GetMapping("/clients/{id}")
    public String clientDetails() {
        return "clients/details";
    }

    @GetMapping("/clients/new")
    public String addClient() {
        return "clients/add";
    }

    @PostMapping("/clients/new")
    public String saveClient(
            @RequestParam String firstName,
            @RequestParam String lastName
    ) {
        saveClient.run(
                firstName.trim(),
                lastName.trim()
        );

        return "redirect:/clients";
    }

    @GetMapping("/clients/{id}/edit")
    public String editClient(@PathVariable String id, Model model) {
        return findClient.run(id)
                .map(client -> {
                    model.addAttribute("client", client);
                    return "clients/edit";
                })
                .orElse("redirect:/clients");
    }

    @PostMapping("/clients/{id}/edit")
    public String updateClient(
            @PathVariable String id,
            @RequestParam String firstName,
            @RequestParam String lastName
    ) {
        boolean updated = updateClient.run(
                id,
                new Client(id, firstName, lastName)
        );

        if (!updated) {
            return "redirect:/clients";
        }

        return "redirect:/clients/" + id;
    }

    @GetMapping("/accounts")
    public String accountList(Model model) {
        model.addAttribute("accounts", listAccounts.run());
        return "accounts/index";
    }

    @GetMapping("/auth/login")
    public String login() {
        return "auth/login";
    }

    @GetMapping("/auth/register")
    public String register() {
        return "auth/register";
    }

    @GetMapping("/clients/{id}/accounts/new")
    public String addAccount(@PathVariable String id) {
        return "accounts/add";
    }

    @GetMapping("/stock-quotes")
    public String stockQuoteList() {
        return "stock-quotes/index";
    }

    @GetMapping("/stock-quotes/new")
    public String addStockQuote() {
        return "stock-quotes/add";
    }

    @GetMapping("/stock-quotes/{id}/edit")
    public String editStockQuote(@PathVariable String id) {
        return "stock-quotes/edit";
    }

    
}
