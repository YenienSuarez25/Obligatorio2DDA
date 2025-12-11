package com.example.obligatoriodda2.Controller;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.obligatoriodda2.Entity.CategoriaEntity;
import com.example.obligatoriodda2.Services.categoriaService;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("Categoria")
@CrossOrigin(origins = "*")
public class CategoriasController {
    @Autowired
    private categoriaService categoriaService;

    @GetMapping("getAll")
    public ResponseEntity<ArrayList<CategoriaEntity>> getAll() {
        return categoriaService.getAll();
    }

    @GetMapping("getCategoria/{id}")
    public ResponseEntity<CategoriaEntity> getCategoria(@PathVariable int id) {
        return categoriaService.getCategoria(id);
    }
    
    @PostMapping("postCategoria")
    public ResponseEntity<?> postCategoria(@RequestBody CategoriaEntity categoria) {      
        return categoriaService.postCategoria(categoria);
    }
    
    @PutMapping("updateCategoria/{id}")
    public ResponseEntity<?> modificarCategoria(@PathVariable int id, @RequestBody CategoriaEntity categoria) {
        return categoriaService.modificarCategoria(id , categoria);
    }

    @DeleteMapping("deleteCategoria/{id}")
    public ResponseEntity<String> eliminarCategoria(@PathVariable int id){
        return categoriaService.eliminarCategoria(id);
    }
    
}
