package com.example.obligatoriodda2.Services;
import java.util.ArrayList;

import org.springframework.http.ResponseEntity;

import com.example.obligatoriodda2.Entity.CategoriaEntity;

public interface categoriaService {

    public ResponseEntity<ArrayList<CategoriaEntity>> getAll();
    public ResponseEntity<?> postCategoria(CategoriaEntity categoria);
    public ResponseEntity<CategoriaEntity> getCategoria(int id);
    public ResponseEntity<?> modificarCategoria(int id, CategoriaEntity categoria);
    public ResponseEntity<String> eliminarCategoria(int id);
}
