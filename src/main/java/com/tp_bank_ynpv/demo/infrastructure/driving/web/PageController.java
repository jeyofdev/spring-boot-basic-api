package com.tp_bank_ynpv.demo.infrastructure.driving.web;

import com.tp_bank_ynpv.demo.domain.usecase.client.FindClient;
import com.tp_bank_ynpv.demo.domain.usecase.client.ListClients;
import com.tp_bank_ynpv.demo.domain.usecase.client.SaveClient;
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

    public PageController(
            ListClients listClients,
            SaveClient saveClient,
            FindClient findClient
    ) {
        this.listClients = listClients;
        this.saveClient = saveClient;
        this.findClient = findClient;
    }


    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("clients", listClients.run());
        return "index";
    }

    @GetMapping("/client")
    public String clientList(Model model) {
        model.addAttribute("clients", listClients.run());
        return "client/index";
    }

    @GetMapping("/client/{id}")
    public String clientDetails(@PathVariable String id,Model model) {
        return findClient.run(id)
                .map(client -> {
                    model.addAttribute("client", client);
                    return "client/details";
                })
                .orElse("redirect:/client");
    }

    @GetMapping("/client/new")
    public String addClient() {
        return "client/add";
    }

    @PostMapping("/client/new")
    public String saveClient(
            @RequestParam String firstName,
            @RequestParam String lastName
    ) {
        saveClient.run(firstName, lastName);

        return "redirect:/";
    }
}
