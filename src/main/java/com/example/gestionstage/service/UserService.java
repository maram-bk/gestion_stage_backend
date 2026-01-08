package com.example.gestionstage.service;

import com.example.gestionstage.model.User;
import com.example.gestionstage.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    public User updateProfil(Long id, String nom, String tel){
        User user = userRepository.findById(id).orElseThrow();
        user.mettreAJourProfil(nom,tel);
        return userRepository.save(user);
    }
    public void resetPassword(Long id,String newPwd){
        User user=userRepository.findById(id).orElseThrow();
        user.changerMotDePasse(newPwd);
        userRepository.save(user);
    }
    public User create(User user){
        return userRepository.save(user);
    }
}
