package com.example.autoloc.controllers;

import com.example.autoloc.dto.AgenceDTO;
import com.example.autoloc.entities.Agence;
import com.example.autoloc.services.IAgenceService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/agence")
public class AgenceController {

    private final IAgenceService agenceService;

    @PostMapping
    public Agence ajouterAgence(@RequestBody AgenceDTO agenceDTO) {
        Agence agence = agenceDTO.toEntity();
        agence.setIdAgence(null); // a la creation, c'est la base qui genere l'id
        return agenceService.ajouterAgence(agence);
    }

    @PutMapping
    public Agence modifierAgence(@RequestBody AgenceDTO agenceDTO) {
        return agenceService.modifierAgence(agenceDTO.toEntity());
    }

    @GetMapping
    public List<Agence> consulterAgences() {
        return agenceService.consulterAgences();
    }

    @GetMapping("/getById/{idAgence}")
    public Agence getByIdAgence(@PathVariable("idAgence") Long idAgence) {
        return agenceService.consulterAgenceById(idAgence);
    }

    @DeleteMapping("/delete/{idAgence}")
    public void deleteAgence(@PathVariable("idAgence") Long idAgence) {
        agenceService.supprimerAgence(idAgence);
    }

    @PostMapping("/ajouterAvecVehicules")
    public Agence ajouterAgenceEtAffecterVehicules(@RequestBody AgenceDTO agenceDTO) {
        Agence agence = agenceDTO.toEntity();
        agence.setIdAgence(null); // a la creation, c'est la base qui genere l'id
        return agenceService.ajouterAgenceEtAffecterVehicules(agence);
    }

    // ===== Atelier Keywords - Partie I =====

    // 4) GET http://localhost:8081/agence/ville/Sousse
    @GetMapping("/ville/{ville}")
    public List<Agence> rechercherParVille(@PathVariable("ville") String ville) {
        return agenceService.rechercherParVille(ville);
    }

    // ===== Atelier JPQL =====

    // 3) GET http://localhost:8081/agence/countVehicules
    @GetMapping("/countVehicules")
    public List<Object[]> countVehiculesByAgence() {
        return agenceService.countVehiculesByAgence();
    }
}
