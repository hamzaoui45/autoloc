package com.example.autoloc.controllers;

import com.example.autoloc.entities.CategorieVehicule;
import com.example.autoloc.entities.Vehicule;
import com.example.autoloc.services.IVehiculeService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/vehicule")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @PostMapping
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @PutMapping
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @GetMapping
    public List<Vehicule> consulterVehicules() {
        return vehiculeService.consulterVehicules();
    }

    @GetMapping("/getById/{idVehicule}")
    public Vehicule getByIdVehicule(@PathVariable("idVehicule") Long idVehicule) {
        return vehiculeService.consulterVehiculeById(idVehicule);
    }

    @DeleteMapping("/delete/{idVehicule}")
    public void deleteVehicule(@PathVariable("idVehicule") Long idVehicule) {
        vehiculeService.supprimerVehicule(idVehicule);
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable("idVehicule") Long idVehicule,
                                       @PathVariable("idEquipement") Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable("idVehicule") Long idVehicule,
                                          @PathVariable("idEquipement") Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    //  Atelier Keywords - Partie I =

    @GetMapping("/marque/{marque}")
    public List<Vehicule> rechercherParMarque(@PathVariable("marque") String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> rechercherParCategorie(@PathVariable("categorie") String categorie) {
        // On recoit un String (ex: "SUV" ou "suv") et on le convertit en enum CategorieVehicule
        CategorieVehicule cat;
        try {
            cat = CategorieVehicule.valueOf(categorie.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Categorie invalide : " + categorie + " (CITADINE, BERLINE, SUV ou UTILITAIRE)");
        }
        return vehiculeService.rechercherParCategorie(cat);
    }

    @GetMapping("/disponibles")
    public List<Vehicule> rechercherVehiculesDisponibles() {
        return vehiculeService.rechercherVehiculesDisponibles();
    }

    // ===== Atelier JPQL =====

    // 1) GET http://localhost:8081/vehicule/agence/1
    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable("idAgence") Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
}
