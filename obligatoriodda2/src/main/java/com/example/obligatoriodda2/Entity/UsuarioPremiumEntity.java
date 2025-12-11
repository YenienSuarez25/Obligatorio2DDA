package com.example.obligatoriodda2.Entity;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class UsuarioPremiumEntity extends UsuarioEntity{

    @JsonFormat(pattern = "yyyy-MM-dd")
    @Column(name = "Fecha Inicio", nullable = false)
    private LocalDate fechaInicio;

    @Column(name = "Descuento", nullable = false)
    private double descuento = 0.20;

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    public UsuarioPremiumEntity() {
        super();
    }

    public UsuarioPremiumEntity(int id, String nombreCompleto, String email, LocalDate fechaRegistro,
                                LocalDate fechaInicio) {
        super(id, nombreCompleto, email, fechaRegistro);
        this.fechaInicio = fechaInicio;
    }
}
