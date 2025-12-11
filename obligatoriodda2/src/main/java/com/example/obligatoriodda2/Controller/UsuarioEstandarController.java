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

import com.example.obligatoriodda2.Entity.UsuarioEstandarEntity;
import com.example.obligatoriodda2.Services.usuarioEstandarService;

@RestController
@RequestMapping("UsuarioEstandar")
@CrossOrigin(origins = "*")
public class UsuarioEstandarController {
    @Autowired
    private usuarioEstandarService usuarioEstandarService;

    @GetMapping("getAll")
    public ResponseEntity<ArrayList<UsuarioEstandarEntity>> getAll() {
        return usuarioEstandarService.getAll();
    }

    @GetMapping("getUsuarioEstandar/{id}")
    public ResponseEntity<UsuarioEstandarEntity> getUsuarioEstandar(@PathVariable int id) {
        return usuarioEstandarService.getUsuarioEstandar(id);
    }
    
    @PostMapping("postUsuarioEstandar")
    public ResponseEntity<?> postUsuarioEstandar(@RequestBody UsuarioEstandarEntity usuarioE) {      
        return usuarioEstandarService.postUsuarioEstandar(usuarioE);
    }
    
    @PutMapping("updateUsuarioEstandar/{id}")
    public ResponseEntity<?> modificarUsuarioEstandar(@PathVariable int id, @RequestBody UsuarioEstandarEntity usuarioE) {
        return usuarioEstandarService.modificarUsuarioEstandar(id , usuarioE);
    }

    @DeleteMapping("deleteUsuarioEstandar/{id}")
    public ResponseEntity<String> eliminarUsuarioEstandar(@PathVariable int id){
        return usuarioEstandarService.eliminarUsuarioEstandar(id);
    }
}
