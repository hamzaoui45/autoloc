package com.example.autoloc.dto;

import com.example.autoloc.entities.Agence;
import com.example.autoloc.entities.Vehicule;

import java.util.ArrayList;
import java.util.List;

// DTO de l'agence : la liste des vehicules est une liste de VehiculeDTO (pas d'entites)
public record AgenceDTO(
        Long idAgence,
        String nom,
        String ville,
        String adresse,
        String telephone,
        List<VehiculeDTO> vehicules
) {

    // Copie les champs du DTO dans une nouvelle entite Agence
    public Agence toEntity() {
        Agence agence = new Agence();
        agence.setIdAgence(idAgence);
        agence.setNom(nom);
        agence.setVille(ville);
        agence.setAdresse(adresse);
        agence.setTelephone(telephone);

        // Chaque VehiculeDTO devient une entite Vehicule
        List<Vehicule> listeVehicules = new ArrayList<>();
        if (vehicules != null) {
            for (VehiculeDTO vehiculeDTO : vehicules) {
                listeVehicules.add(vehiculeDTO.toEntity());
            }
        }
        agence.setVehicules(listeVehicules);
        return agence;
    }
}
