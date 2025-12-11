package com.example.obligatoriodda2.Repository;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.obligatoriodda2.Entity.UsuarioEstandarEntity;

public interface usuarioEstandarRepository extends JpaRepository<UsuarioEstandarEntity, Integer>{
    public ArrayList<UsuarioEstandarEntity> findAllById(int id);
    public ArrayList<UsuarioEstandarEntity> findAll();
}
