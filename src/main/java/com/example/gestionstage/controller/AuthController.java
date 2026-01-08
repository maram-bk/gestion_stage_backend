package com.example.gestionstage.controller;

import com.example.gestionstage.dto.LoginRequest;
import com.example.gestionstage.dto.LoginResponse;
import com.example.gestionstage.model.User;
import com.example.gestionstage.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {
    @Autowired
    private AuthService authService;
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){
        User user=authService.login(request.getEmail(),request.getPassword());
        LoginResponse res=new LoginResponse();
        res.setId(user.getId());
        res.setNom(user.getNom());
        res.setEmail(user.getEmail());
        res.setRole(user.getRole());
        return res;
    }
    @PostMapping("/logout")
    public String logout(){
        return "Déconnexion réussie";
    }
}
