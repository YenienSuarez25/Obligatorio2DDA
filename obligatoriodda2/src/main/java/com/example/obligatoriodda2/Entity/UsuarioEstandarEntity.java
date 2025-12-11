package com.example.obligatoriodda2.Entity;
import java.time.LocalDate;

import jakarta.persistence.Entity;

@Entity
public class UsuarioEstandarEntity extends UsuarioEntity{
    public UsuarioEstandarEntity(){
        super();
    }
    public UsuarioEstandarEntity(int id, String nombreCompleto, String email, LocalDate fechaRegistro) {
        super(id, nombreCompleto, email, fechaRegistro);
    }
}
