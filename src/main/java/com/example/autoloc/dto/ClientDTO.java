package com.example.autoloc.dto;

import com.example.autoloc.entities.Client;

import java.time.LocalDate;

// DTO = objet simple qui contient seulement les champs que l'API accepte.
// Ce n'est pas une @Entity : Spring ne peut pas l'enregistrer directement en base.
public record ClientDTO(
        Long idClient,
        String nom,
        String prenom,
        String email,
        String telephone,
        String numPermis,
        LocalDate dateInscription
) {

    // Copie les champs du DTO dans une nouvelle entite Client
    public Client toEntity() {
        Client client = new Client();
        client.setIdClient(idClient);
        client.setNom(nom);
        client.setPrenom(prenom);
        client.setEmail(email);
        client.setTelephone(telephone);
        client.setNumPermis(numPermis);
        client.setDateInscription(dateInscription);
        return client;
    }
}
