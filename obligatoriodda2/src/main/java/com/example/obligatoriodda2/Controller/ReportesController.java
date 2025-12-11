package com.example.obligatoriodda2.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.obligatoriodda2.Services.reportesService;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("Reporte")
@CrossOrigin(origins = "*")
public class ReportesController {

    @Autowired
    public reportesService repoService;

    @GetMapping("ContConNReprod")
    public ResponseEntity<?> ListarContXNReprod() {
        return repoService.ListarContXNReprod();
    }
    
    @GetMapping("UsuariosXFechaReg")
    public ResponseEntity<?> UsuariosXFechaReg(@RequestParam LocalDate fecha) {
        return repoService.UsuariosXFechaReg(fecha);
    }

    @GetMapping("ReproduccionesXUsuario")
    public ResponseEntity<?> reproXUsuario(@RequestParam int idUsuario) {
        return repoService.ReproduccionesXUsuario(idUsuario);
    }
    
    @GetMapping("PromedioCalificacion")
    public ResponseEntity<?> promedioCalificacion(@RequestParam int idContenido) {
        return repoService.PromedioCalificacion(idContenido);
    }

    @GetMapping("ContenidosPorFecha")
    public ResponseEntity<?> contenidosPorFecha(@RequestParam LocalDate fecha) {
        return repoService.ContenidosXFecha(fecha);
    }
}
