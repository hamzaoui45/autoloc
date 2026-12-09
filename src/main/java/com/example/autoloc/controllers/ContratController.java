package com.example.autoloc.controllers;

import com.example.autoloc.dto.ContratDTO;
import com.example.autoloc.entities.Contrat;
import com.example.autoloc.services.IContratService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/contrat")
public class ContratController {

    private final IContratService contratService;

    @PostMapping
    public Contrat ajouterContrat(@RequestBody ContratDTO contratDTO) {
        Contrat contrat = contratDTO.toEntity();
        contrat.setIdContrat(null); // a la creation, c'est la base qui genere l'id
        return contratService.ajouterContrat(contrat);
    }

    @PutMapping
    public Contrat modifierContrat(@RequestBody ContratDTO contratDTO) {
        return contratService.modifierContrat(contratDTO.toEntity());
    }

    @GetMapping
    public List<Contrat> consulterContrats() {
        return contratService.ConsulterContrats();
    }

    @GetMapping("/getById/{idContrat}")
    public Contrat getByIdContrat(@PathVariable("idContrat") Long idContrat) {
        return contratService.consulterContratById(idContrat);
    }

    @DeleteMapping("/delete/{idContrat}")
    public void deleteContrat(@PathVariable("idContrat") Long idContrat) {
        contratService.supprimerContrat(idContrat);
    }
}