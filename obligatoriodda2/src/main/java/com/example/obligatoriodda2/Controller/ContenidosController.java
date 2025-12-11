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

import com.example.obligatoriodda2.Entity.ContenidoEntity;
import com.example.obligatoriodda2.Services.contenidoService;

@RestController
@RequestMapping("Contenido")
@CrossOrigin(origins = "*")
public class ContenidosController {
   @Autowired
    private contenidoService contenidoService;

    @GetMapping("getAll")
    public ResponseEntity<ArrayList<ContenidoEntity>> getAll() {
        return contenidoService.getAll();
    }

    @GetMapping("getContenido/{id}")
    public ResponseEntity<ContenidoEntity> getContenido(@PathVariable int id) {
        return contenidoService.getContenido(id);
    }
    
    @PostMapping("postContenido")
    public ResponseEntity<?> postContenido(@RequestBody ContenidoEntity contenido) {      
        return contenidoService.postContenido(contenido);
    }
    
    @PutMapping("updateContenido/{id}")
    public ResponseEntity<?> modificarContenido(@PathVariable int id, @RequestBody ContenidoEntity contenido) {
        return contenidoService.modificarContenido(id , contenido);
    }

    @DeleteMapping("deleteContenido/{id}")
    public ResponseEntity<String> eliminarContenido(@PathVariable int id){
        return contenidoService.eliminarContenido(id);
    } 
}
