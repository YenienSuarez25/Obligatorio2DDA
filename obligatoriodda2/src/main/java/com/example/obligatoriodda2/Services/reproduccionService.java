package com.example.obligatoriodda2.Services;

import java.util.ArrayList;

import org.springframework.http.ResponseEntity;

import com.example.obligatoriodda2.DTO.reproduccionDTO;
import com.example.obligatoriodda2.Entity.ReproduccionEntity;

public interface reproduccionService {
    public ResponseEntity<ArrayList<ReproduccionEntity>> getAll();
    public ResponseEntity<?> postReproduccion(reproduccionDTO dto);
    public ResponseEntity<ReproduccionEntity> getReproduccion(int id);
    public ResponseEntity<?> modificarReproduccion(int id, reproduccionDTO dto);
    public ResponseEntity<String> eliminarReproduccion(int id);
}
