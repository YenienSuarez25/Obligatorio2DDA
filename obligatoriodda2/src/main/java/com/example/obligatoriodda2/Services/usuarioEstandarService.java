package com.example.obligatoriodda2.Services;

import java.util.ArrayList;

import org.springframework.http.ResponseEntity;

import com.example.obligatoriodda2.Entity.UsuarioEstandarEntity;

public interface usuarioEstandarService {
    public ResponseEntity<ArrayList<UsuarioEstandarEntity>> getAll();
    public ResponseEntity<?> postUsuarioEstandar(UsuarioEstandarEntity usuarioEstandar);
    public ResponseEntity<UsuarioEstandarEntity> getUsuarioEstandar(int id);
    public ResponseEntity<?> modificarUsuarioEstandar(int id, UsuarioEstandarEntity usuarioEstandar);
    public ResponseEntity<String> eliminarUsuarioEstandar(int id);
}
