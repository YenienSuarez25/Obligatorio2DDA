package com.example.obligatoriodda2.DTO;

public class promedioContenidoDTO {
    private String nombreContenido;
    private double promedio;

    public promedioContenidoDTO(String nombreContenido, double promedio) {
        this.nombreContenido = nombreContenido;
        this.promedio = promedio;
    }

    public String getNombreContenido() {
        return nombreContenido;
    }

    public double getPromedio() {
        return promedio;
    }
}
