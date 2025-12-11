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

import com.example.obligatoriodda2.DTO.reproduccionDTO;
import com.example.obligatoriodda2.Entity.ReproduccionEntity;
import com.example.obligatoriodda2.Services.reproduccionService;

@RestController
@RequestMapping("Reproduccion")
@CrossOrigin(origins = "*")
public class ReproduccionController {
    @Autowired
    private reproduccionService reproduccionService;

    @GetMapping("getAll")
    public ResponseEntity<ArrayList<ReproduccionEntity>> getAll() {
        return reproduccionService.getAll();
    }

    @GetMapping("getReproduccion/{id}")
    public ResponseEntity<ReproduccionEntity> getReproduccion(@PathVariable int id) {
        return reproduccionService.getReproduccion(id);
    }
    
    @PostMapping("postReproduccion")
    public ResponseEntity<?> postReproduccion(@RequestBody reproduccionDTO dto) {      
        return reproduccionService.postReproduccion(dto);
    }
    
    @PutMapping("updateReproduccion/{id}")
    public ResponseEntity<?> modificarReproduccion(@PathVariable int id, @RequestBody reproduccionDTO dto) {
        return reproduccionService.modificarReproduccion(id , dto);
    }

    @DeleteMapping("deleteReproduccion/{id}")
    public ResponseEntity<String> eliminarReproduccion(@PathVariable int id){
        return reproduccionService.eliminarReproduccion(id);
    } 
}
