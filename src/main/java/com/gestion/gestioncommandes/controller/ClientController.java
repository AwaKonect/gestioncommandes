package com.gestion.gestioncommandes.controller;

import com.gestion.gestioncommandes.entity.Client;
import com.gestion.gestioncommandes.repository.ClientRepository;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin(origins = "*")
public class ClientController {

    private final ClientRepository clientRepository;

    public ClientController(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    // 1. Ajouter un client
    @PostMapping
    public Client ajouterClient(@RequestBody Client client) {
        return clientRepository.save(client);
    }

    // 2. Afficher tous les clients
    @GetMapping
    public List<Client> afficherClients() {
        return clientRepository.findAll();
    }

    // 3. Afficher un client par son ID
    @GetMapping("/{id}")
    public ResponseEntity<Client> afficherClient(@PathVariable Long id) {

        return clientRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. Modifier un client
    @PutMapping("/{id}")
    public ResponseEntity<Client> modifierClient(
            @PathVariable Long id,
            @RequestBody Client client
    ) {

        return clientRepository.findById(id)
                .map(clientExistant -> {

                    clientExistant.setFirstname(client.getFirstname());
                    clientExistant.setLastname(client.getLastname());
                    clientExistant.setEmail(client.getEmail());

                    Client modifie = clientRepository.save(clientExistant);

                    return ResponseEntity.ok(modifie);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // 5. Supprimer un client
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimerClient(@PathVariable Long id) {

        if (!clientRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        clientRepository.deleteById(id);

        return ResponseEntity.noContent().build();
    }
}