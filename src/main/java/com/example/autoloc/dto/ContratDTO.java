package com.example.autoloc.dto;

import com.example.autoloc.entities.Contrat;
import com.example.autoloc.entities.Reservation;

import java.math.BigDecimal;
import java.time.LocalDate;

// DTO du contrat : on recoit seulement l'id de la reservation, pas tout l'objet
public record ContratDTO(
        Long idContrat,
        LocalDate dateSignature,
        BigDecimal montantTotal,
        boolean valide,
        Long idReservation
) {

    // Copie les champs du DTO dans une nouvelle entite Contrat
    public Contrat toEntity() {
        Contrat contrat = new Contrat();
        contrat.setIdContrat(idContrat);
        contrat.setDateSignature(dateSignature);
        contrat.setMontantTotal(montantTotal);
        contrat.setValide(valide);

        if (idReservation != null) {
            Reservation reservation = new Reservation();
            reservation.setIdReservation(idReservation);
            contrat.setReservation(reservation);
        }
        return contrat;
    }
}
