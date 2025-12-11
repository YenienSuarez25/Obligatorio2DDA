package com.example.obligatoriodda2.DTO;

import com.example.obligatoriodda2.Entity.ContenidoEntity;

public class contenidoReprodDTO {
    private ContenidoEntity contenido;
    private int cantReprod;

    public contenidoReprodDTO(ContenidoEntity contenido, int cantReprod) {
        this.contenido = contenido;
        this.cantReprod = cantReprod;
    }

    public ContenidoEntity getContenido() {
        return contenido;
    }

    public int getCantReprod() {
        return cantReprod;
    }
}
