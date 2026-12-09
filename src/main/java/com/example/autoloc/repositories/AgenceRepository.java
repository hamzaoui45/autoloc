package com.example.autoloc.repositories;

import com.example.autoloc.entities.Agence;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;

public interface AgenceRepository extends JpaRepository<Agence,Long> {
    List<Agence> findByVille(String ville);

    @Query("SELECT a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}
