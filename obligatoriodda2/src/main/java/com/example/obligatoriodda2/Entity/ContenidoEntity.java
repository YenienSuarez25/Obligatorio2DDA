package com.example.obligatoriodda2.Entity;
import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class ContenidoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "Titulo", nullable = false, length = 100)
    private String titulo;

    @Column(name = "Descripcion", nullable = false, length = 100)
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private CategoriaEntity categoria;

    @Column(name = "Duracion", nullable = false)
    private int duracion;

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "Fecha de estreno", nullable = false)
    private LocalDate fechaEstreno;

    @Column(name = "Precio de suscripcion", nullable = false)
    private double precio;

    @Column(name = "Imagen", nullable = false, length = 500)
    private String imagen;

    @Column(name = "Exclusivo", nullable = false)
    private Boolean exclusivo;

    public int getId(){
        return this.id;
    }

    public String getTitulo(){
        return this.titulo;
    }

    public String getDescripcion(){
        return this.descripcion;
    }

    public CategoriaEntity getCategoria(){
        return this.categoria;
    }
    
    public int getDuracion(){
        return this.duracion;
    }

    public LocalDate getFechaEstreno(){
        return this.fechaEstreno;
    }

    public double getPrecio(){
        return this.precio;
    }

    public String getImagen(){
        return this.imagen;
    }

    public Boolean getExclusivo(){
        return this.exclusivo;
    }

    public void setId(int id){
        this.id = id;
    } 

    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }

    public void setCategoria(CategoriaEntity categoria){
        this.categoria = categoria;
    }

    public void setDuracion(int duracion){
        this.duracion = duracion;
    }

    public void setFechaEstreno(LocalDate fechaEstreno){
        this.fechaEstreno = fechaEstreno;
    }

    public void setPrecio(double precio){
        this.precio = precio;
    }

    public void setImagen(String imagen){
        this.imagen = imagen;
    }

    public void setExclusivo(Boolean exclusivo){
        this.exclusivo = exclusivo;
    }

    @Override
    public String toString(){
        return "Contenido: " + this.id + 
                         " " + this.titulo + 
                         " " + this.descripcion + 
                         " " + this.categoria.getNombre() + 
                         " " + this.duracion +
                         " " + this.fechaEstreno +
                         " " + this.precio +
                         " " + this.imagen +
                         " " + this.exclusivo;
    }

    public ContenidoEntity(int id, String titulo, String descripcion, CategoriaEntity categoria, int duracion, LocalDate fechaEstreno, double precio, String imagen, Boolean exclusivo){
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.categoria = categoria;
        this.duracion = duracion;
        this.fechaEstreno = fechaEstreno;
        this.precio = precio;
        this.imagen = imagen;
        this.exclusivo = exclusivo;
    }

    public ContenidoEntity(){}
}
