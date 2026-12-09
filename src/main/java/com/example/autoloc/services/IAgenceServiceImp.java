package com.example.autoloc.services;

import com.example.autoloc.entities.Agence;
import com.example.autoloc.entities.Vehicule;
import com.example.autoloc.repositories.AgenceRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@AllArgsConstructor
public class IAgenceServiceImp implements IAgenceService {

    private static final ZoneId ZONE_TUNIS = ZoneId.of("Africa/Tunis");
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final AgenceRepository agenceRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }

    @Override
    public List<Agence> consulterAgences() {
        return agenceRepository.findAll();
    }

    @Override
    public Agence consulterAgenceById(Long idAgence) {
        return agenceRepository.findById(idAgence).orElse(null);
    }

    @Override
    public void supprimerAgence(Long idAgence) {
        agenceRepository.deleteById(idAgence);
    }

    @Override
    @Transactional
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {
        // 1) Affecter chaque véhicule à l'agence (côté propriétaire = Vehicule)
        if (agence.getVehicules() != null) {
            for (Vehicule vehicule : agence.getVehicules()) {
                vehicule.setAgence(agence);
            }
        }

        // 2) Enregistrer l'agence : les véhicules sont enregistrés en cascade (PERSIST)
        return agenceRepository.save(agence);
    }

    // Atelier Keywords - Partie 1
    @Override
    public List<Agence> rechercherParVille(String ville) {
        return agenceRepository.findByVille(ville);
    }

    //Q2
    @Override
    @Scheduled(fixedDelay = 2, timeUnit = TimeUnit.MINUTES)
    public void suivreNombreAgences() {
        List<Agence> agences = agenceRepository.findAll();
        int total = agences.size();
        String date = LocalDateTime.now(ZONE_TUNIS).format(FORMAT);
        log.info("[Suivi agences] Nombre total d'agences : {}", total);
        log.info("[Suivi agences] Date et heure de la vérification : {}", date);
    }

    // ===== Atelier JPQL =====
    @Override
    public List<Object[]> countVehiculesByAgence() {
        return agenceRepository.countVehiculesByAgence();
    }
}
