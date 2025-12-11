package com.example.obligatoriodda2.Entity;
import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.OneToMany;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class UsuarioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "Nombre Completo", nullable = false, length = 100)
    private String nombreCompleto;

    @Column(name = "Email", nullable = false, length = 100)
    private String email;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "Fecha Registro", nullable = false)
    private LocalDate fechaRegistro;

    @OneToMany(mappedBy = "usuario")
    @JsonIgnore
    private List<ReproduccionEntity> reproducciones;

    public int getId(){
        return this.id;
    }

    public String getNombreCompleto(){
        return this.nombreCompleto;
    }

    public String getEmail(){
        return this.email;
    }

    public LocalDate getFechaRegistro(){
        return this.fechaRegistro;
    }

    public List<ReproduccionEntity> getReproducciones() {
        return reproducciones;
    }

    public void setId(int id){
        this.id = id;
    } 

    public void setNombreCompleto(String nombreCompleto){
        this.nombreCompleto = nombreCompleto;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public void setFechaRegistro(LocalDate fechaRegistro){
        this.fechaRegistro = fechaRegistro;
    }

    public void setReproducciones(List<ReproduccionEntity> reproducciones) {
        this.reproducciones = reproducciones;
    }

    @Override
    public String toString(){
        return this.id  + " " + this.nombreCompleto + " " + this.email + " " + this.fechaRegistro;
    }

    public UsuarioEntity(int id, String nombreCompleto, String email, LocalDate fechaRegistro){
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
        this.fechaRegistro = fechaRegistro;
    }

    public UsuarioEntity(){}
}
