package com.example.obligatoriodda2.Repository;
import java.util.ArrayList;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.obligatoriodda2.Entity.ContenidoEntity;

public interface contenidoRepository extends JpaRepository<ContenidoEntity, Integer> {
    public ArrayList<ContenidoEntity> findAllById(int id);
    public ArrayList<ContenidoEntity> findAll();
}
