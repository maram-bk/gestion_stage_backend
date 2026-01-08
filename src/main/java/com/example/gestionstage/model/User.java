package com.example.gestionstage.model;


import com.example.gestionstage.model.enums.Role;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String email;
    private String password;
    private String tel;
    @Enumerated(EnumType.STRING)
    private Role role;
    private LocalDateTime dateCreation;
    private Boolean actif;

    public User(){
        this.dateCreation=LocalDateTime.now();
        this.actif=true;
    }

    public void activer(){
        this.actif=true;
    }
    public void desactiver(){
        this.actif=false;
    }
    public boolean estAdmin(){
        return this.role==Role.ADMIN;
    }
    public boolean verifierMotDePasse(String pwd){
        return this.password.equals(pwd);
    }
    public void changerMotDePasse(String newPwd){
        this.password=newPwd;
    }
    public void mettreAJourProfil(String nom,String tel){
        this.nom=nom;
        this.tel=tel;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(LocalDateTime dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Boolean getActif() {
        return actif;
    }

    public void setActif(Boolean actif) {
        this.actif = actif;
    }
}
