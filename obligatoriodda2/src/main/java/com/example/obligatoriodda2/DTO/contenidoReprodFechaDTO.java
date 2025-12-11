package com.example.obligatoriodda2.DTO;

import java.time.LocalDate;

public class contenidoReprodFechaDTO {
    private String titulo;
    private LocalDate fecha;

    public contenidoReprodFechaDTO(String titulo, LocalDate fecha) {
        this.titulo = titulo;
        this.fecha = fecha;
    }

    public String getTitulo() {
        return titulo;
    }

    public LocalDate getFecha() {
        return fecha;
    }
}
