package com.example.obligatoriodda2.Repository;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.obligatoriodda2.Entity.ReproduccionEntity;

public interface reproduccionRepository extends JpaRepository<ReproduccionEntity, Integer>{
    public ArrayList<ReproduccionEntity> findAllById(int id);
    public ArrayList<ReproduccionEntity> findAll();
}
 