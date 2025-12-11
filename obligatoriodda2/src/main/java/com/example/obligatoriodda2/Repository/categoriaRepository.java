package com.example.obligatoriodda2.Repository;

import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.obligatoriodda2.Entity.CategoriaEntity;

public interface categoriaRepository extends JpaRepository<CategoriaEntity, Integer>{
    public ArrayList<CategoriaEntity> findAllById(int id);
    public ArrayList<CategoriaEntity> findAll();
}
