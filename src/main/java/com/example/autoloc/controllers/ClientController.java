package com.example.autoloc.controllers;

import com.example.autoloc.dto.ClientRequestDto;
import com.example.autoloc.dto.ClientResponseDto;
import com.example.autoloc.services.IClientService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/clients")
public class ClientController {

    private final IClientService clientService;

    // POST http://localhost:8081/api/clients
    // @Valid : verifie les contraintes du DTO (nom et prenom obligatoires)
    @PostMapping
    public ResponseEntity<ClientResponseDto> ajouterClient(@Valid @RequestBody ClientRequestDto clientRequestDto) {
        ClientResponseDto clientCree = clientService.ajouterClient(clientRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(clientCree);
    }

    // GET http://localhost:8081/api/clients/1
    @GetMapping("/{id}")
    public ClientResponseDto consulterClientById(@PathVariable("id") Long id) {
        return clientService.consulterClientById(id);
    }

    // GET http://localhost:8081/api/clients
    @GetMapping
    public List<ClientResponseDto> consulterClients() {
        return clientService.consulterClients();
    }

    // PUT http://localhost:8081/api/clients/1
    @PutMapping("/{id}")
    public ClientResponseDto modifierClient(@PathVariable("id") Long id,
                                            @Valid @RequestBody ClientRequestDto clientRequestDto) {
        return clientService.modifierClient(id, clientRequestDto);
    }

    // DELETE http://localhost:8081/api/clients/1
    @DeleteMapping("/{id}")
    public void supprimerClient(@PathVariable("id") Long id) {
        clientService.supprimerClient(id);
    }

    // ===== Atelier JPQL =====

    // GET http://localhost:8081/api/clients/countReservations
    @GetMapping("/countReservations")
    public List<Object[]> countReservationsByClient() {
        return clientService.countReservationsByClient();
    }
}
