package com.example.gestionstage.controller;

import com.example.gestionstage.dto.UpdateProfilRequest;
import com.example.gestionstage.model.User;
import com.example.gestionstage.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping
    public User create(@RequestBody User user){
        return userService.create(user);
    }
    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody UpdateProfilRequest req){
        return userService.updateProfil(id,req.getNom(),req.getTel());
    }
}
