package com.example.obligatoriodda2.Services;

import java.util.ArrayList;

import org.springframework.http.ResponseEntity;

import com.example.obligatoriodda2.Entity.ContenidoEntity;

public interface contenidoService {
    public ResponseEntity<ArrayList<ContenidoEntity>> getAll();
    public ResponseEntity<?> postContenido(ContenidoEntity contenido);
    public ResponseEntity<ContenidoEntity> getContenido(int id);
    public ResponseEntity<?> modificarContenido(int id, ContenidoEntity contenido);
    public ResponseEntity<String> eliminarContenido(int id);
}
