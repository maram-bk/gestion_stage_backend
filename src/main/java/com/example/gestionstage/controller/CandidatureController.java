package com.example.gestionstage.controller;

import com.example.gestionstage.model.Candidature;
import com.example.gestionstage.service.CandidatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidatures")
public class CandidatureController {
    @Autowired
    private CandidatureService candidatureService;
    @PostMapping("/submit/{userId}")
    public Candidature submit(@PathVariable Long userId,@RequestBody Candidature c){
        return candidatureService.submitCandidature(userId,c);
    }
    @PutMapping("/valider/{id}")
    public Candidature valider(@PathVariable Long id){
        return candidatureService.valider(id);
    }
    @PutMapping("/rejeter/{id}")
    public Candidature rejeter(@PathVariable Long id){
        return candidatureService.rejeter(id);
    }
    @GetMapping
    public List<Candidature> all(){
        return candidatureService.findAll();
    }
}
