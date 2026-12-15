package com.ibtissam.clientms.web;

import com.ibtissam.clientms.entities.Client;
import com.ibtissam.clientms.repositories.ClientRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/clients")

public class ClientRestController {
    public ClientRestController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }
    private final ClientRepository clientRepository;


    @GetMapping
    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    @GetMapping("/{id}")
    public Client findById(@PathVariable Long id) {
        return clientRepository.findById(id).get();
    }

}