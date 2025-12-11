package com.example.obligatoriodda2.Repository;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.obligatoriodda2.Entity.UsuarioPremiumEntity;

public interface usuarioPremiumRepository extends JpaRepository<UsuarioPremiumEntity, Integer>{
    public ArrayList<UsuarioPremiumEntity> findAllById(int id);
    public ArrayList<UsuarioPremiumEntity> findAll();
}
