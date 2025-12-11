package com.example.obligatoriodda2.Controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.obligatoriodda2.Entity.UsuarioPremiumEntity;
import com.example.obligatoriodda2.Services.usuarioPremiumService;

@RestController
@RequestMapping("UsuarioPremium")
@CrossOrigin(origins = "*")
public class UsuarioPremiumController {
    @Autowired
    private usuarioPremiumService usuarioPremiumService;

    @GetMapping("getAll")
    public ResponseEntity<ArrayList<UsuarioPremiumEntity>> getAll() {
        return usuarioPremiumService.getAll();
    }

    @GetMapping("getUsuarioPremium/{id}")
    public ResponseEntity<UsuarioPremiumEntity> getUsuarioPremium(@PathVariable int id) {
        return usuarioPremiumService.getUsuarioPremium(id);
    }
    
    @PostMapping("postUsuarioPremium")
    public ResponseEntity<?> postUsuarioPremium(@RequestBody UsuarioPremiumEntity usuarioP) {      
        return usuarioPremiumService.postUsuarioPremium(usuarioP);
    }
    
    @PutMapping("updateUsuarioPremium/{id}")
    public ResponseEntity<?> modificarUsuarioPremium(@PathVariable int id, @RequestBody UsuarioPremiumEntity usuarioP) {
        return usuarioPremiumService.modificarUsuarioPremium(id , usuarioP);
    }

    @DeleteMapping("deleteUsuarioPremium/{id}")
    public ResponseEntity<String> eliminarUsuarioPremium(@PathVariable int id){
        return usuarioPremiumService.eliminarUsuarioPremium(id);
    }
}
