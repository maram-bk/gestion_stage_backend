package com.example.gestionstage.service;

import com.example.gestionstage.model.Candidature;
import com.example.gestionstage.model.User;
import com.example.gestionstage.model.enums.Statut;
import com.example.gestionstage.repository.CandidatureRepository;
import com.example.gestionstage.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidatureService {
    @Autowired
    private CandidatureRepository candidatureRepository;
    public Candidature valider(Long id){
        Candidature c=candidatureRepository.findById(id).orElseThrow();
        c.valider();
        return candidatureRepository.save(c);
    }
    public Candidature rejeter(Long id){
        Candidature c=candidatureRepository.findById(id).orElseThrow();
        c.rejeter();
        return candidatureRepository.save(c);
    }
    @Autowired
    private UserRepository userRepository;
    public Candidature submitCandidature(Long userId,Candidature c){
        User satgiaire=userRepository.findById(userId).orElseThrow();
        c.setStagiaire(satgiaire);
        c.setStatut(Statut.EN_ATTENTE);
        return candidatureRepository.save(c);
    }

    public List<Candidature> findAll() {
        return candidatureRepository.findAll();
    }
}
