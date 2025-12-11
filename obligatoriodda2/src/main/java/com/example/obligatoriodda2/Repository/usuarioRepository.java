package com.example.obligatoriodda2.Repository;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.obligatoriodda2.Entity.UsuarioEntity;

public interface usuarioRepository extends JpaRepository<UsuarioEntity, Integer>{
    public ArrayList<UsuarioEntity> findAllById(int id);
    public ArrayList<UsuarioEntity> findAll();
}

