package com.example.obligatoriodda2.Entity;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class CategoriaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "Nombre", nullable = false, length = 100)
    private String nombre;

    @OneToMany(mappedBy = "categoria")
    @JsonIgnore
    private List<ContenidoEntity> contenidos;

    public int getId(){
        return this.id;
    }

    public String getNombre(){
        return this.nombre;
    }

    public List<ContenidoEntity> getContenidos(){
        return this.contenidos;
    }

    public void setId(int id){
        this.id = id;
    } 

    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public void setContenidos(List<ContenidoEntity> contenidos){
        this.contenidos = contenidos;
    }

    @Override
    public String toString(){
        return "Categoria: " + this.id + " " + this.nombre;
    }

    public CategoriaEntity(int id, String nombre){
        this.id = id;
        this.nombre = nombre;
    }
    public CategoriaEntity(){}
}
