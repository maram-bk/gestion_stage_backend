package com.example.gestionstage.service;

import com.example.gestionstage.model.User;
import com.example.gestionstage.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;
    public User login(String email, String password){
        User user=userRepository.findByEmail(email).orElseThrow(
                ()-> new RuntimeException("Utilisateur introuvable")
        );
        if(!user.verifierMotDePasse(password)){
            throw new RuntimeException("Mot de passe incorrect");
        }
        return user;
    }
    public void logout(){}
}
