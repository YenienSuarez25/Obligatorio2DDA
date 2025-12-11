package com.example.obligatoriodda2.DTO;

import java.time.LocalDateTime;

public class reproduccionDTO {
    private int usuarioId;
    private int contenidoId;
    private LocalDateTime fechaHora;
    private int duracionReproducida;
    private int calificacion;

    public reproduccionDTO() {
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getContenidoId() {
        return contenidoId;
    }

    public void setContenidoId(int contenidoId) {
        this.contenidoId = contenidoId;
    }

    public LocalDateTime getFechaHora(){
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora){
        this.fechaHora = fechaHora;
    }

    public int getDuracionReproducida() {
        return duracionReproducida;
    }

    public void setDuracionReproducida(int duracionReproducida) {
        this.duracionReproducida = duracionReproducida;
    }

    public int getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }
}
