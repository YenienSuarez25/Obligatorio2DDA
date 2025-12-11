package com.example.obligatoriodda2.Services;

import java.time.LocalDate;

import org.springframework.http.ResponseEntity;

public interface reportesService {
    public ResponseEntity<?> ListarContXNReprod();
    public ResponseEntity<?> UsuariosXFechaReg(LocalDate fecha);
    public ResponseEntity<?> ReproduccionesXUsuario(int idUsuario);
    public ResponseEntity<?> PromedioCalificacion(int idContenido);
    public ResponseEntity<?> ContenidosXFecha(LocalDate fecha);
}
