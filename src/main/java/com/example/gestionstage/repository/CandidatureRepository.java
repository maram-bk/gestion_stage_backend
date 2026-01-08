package com.example.gestionstage.repository;

import com.example.gestionstage.model.Candidature;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CandidatureRepository extends JpaRepository<Candidature, Long> {
    List<Candidature> findByStagiaire(Long id);
}
