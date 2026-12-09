package com.example.autoloc.dto;

import com.example.autoloc.entities.CategorieVehicule;
import com.example.autoloc.entities.StatutVehicule;
import com.example.autoloc.entities.Vehicule;

import java.math.BigDecimal;

// DTO du vehicule : seulement les champs qu'on accepte dans le JSON
public record VehiculeDTO(
        Long idVehicule,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut
) {

    // Copie les champs du DTO dans une nouvelle entite Vehicule
    public Vehicule toEntity() {
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(idVehicule);
        vehicule.setImmatriculation(immatriculation);
        vehicule.setMarque(marque);
        vehicule.setModele(modele);
        vehicule.setCategorie(categorie);
        vehicule.setTarifJournalier(tarifJournalier);
        vehicule.setStatut(statut);
        return vehicule;
    }
}
