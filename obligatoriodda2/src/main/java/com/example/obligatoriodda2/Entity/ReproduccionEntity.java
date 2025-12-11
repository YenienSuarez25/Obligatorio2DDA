package com.example.obligatoriodda2.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ReproduccionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private UsuarioEntity usuario;

    @ManyToOne
    @JoinColumn(name = "contenido_id")
    private ContenidoEntity contenido;

    @Column(name = "Fecha y Hora", nullable = false)
    private LocalDateTime fechaHora;
    
    @Column(name = "Duracion de Reproduccion", nullable = false)
    private int duracionReproducida;

    @Column(name = "Calificacion", nullable = false)
    private int calificacion;

    public int getId(){
        return this.id;
    }

    public UsuarioEntity getUsuario(){
        return this.usuario;
    }

    public ContenidoEntity getContenido(){
        return this.contenido;
    }

    public LocalDateTime getFechaHora(){
        return this.fechaHora;
    }

    public int getDuracionReproducida(){
        return this.duracionReproducida;
    }

    public int getCalificacion(){
        return this.calificacion;
    }

    public void setId(int id){
        this.id = id;
    }

    public void setUsuario(UsuarioEntity usuario){
        this.usuario = usuario;
    }

    public void setContenido(ContenidoEntity contenido){
        this.contenido = contenido;
    }

    public void setFechaHora(LocalDateTime fechaHora){
        this.fechaHora = fechaHora;
    }

    public void setDuracionReproducida(int duracionReproducida){
        this.duracionReproducida = duracionReproducida;
    }

    public void setCalificacion(int calificacion){
        this.calificacion = calificacion;
    }

    @Override
    public String toString(){
        return "Reproduccion: " + this.id + 
                            " " + this.usuario.getNombreCompleto() + 
                            " " + this.contenido.getTitulo() + 
                            " " + this.fechaHora + 
                            " " + this.duracionReproducida +
                            " " + this.calificacion;
    }

    public ReproduccionEntity(int id, UsuarioEntity usuario, ContenidoEntity contenido, LocalDateTime fechaHora, int duracionReproducida, int calificacion){
        this.id = id;
        this.usuario = usuario;
        this.contenido = contenido;
        this.fechaHora = fechaHora;
        this.duracionReproducida = duracionReproducida;
        this.calificacion = calificacion;
    }

    public ReproduccionEntity(){}
}
