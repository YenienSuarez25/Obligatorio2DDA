package com.example.obligatoriodda2.Services;

import java.util.ArrayList;

import org.springframework.http.ResponseEntity;

import com.example.obligatoriodda2.Entity.UsuarioPremiumEntity;

public interface usuarioPremiumService {
    public ResponseEntity<ArrayList<UsuarioPremiumEntity>> getAll();
    public ResponseEntity<?> postUsuarioPremium(UsuarioPremiumEntity usuarioP);
    public ResponseEntity<UsuarioPremiumEntity> getUsuarioPremium(int id);
    public ResponseEntity<?> modificarUsuarioPremium(int id, UsuarioPremiumEntity usuarioP);
    public ResponseEntity<String> eliminarUsuarioPremium(int id);
}
