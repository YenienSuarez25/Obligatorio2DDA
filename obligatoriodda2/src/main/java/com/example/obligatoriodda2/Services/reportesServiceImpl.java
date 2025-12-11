package com.example.obligatoriodda2.Services;

import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.obligatoriodda2.DTO.contenidoReprodDTO;
import com.example.obligatoriodda2.DTO.contenidoReprodFechaDTO;
import com.example.obligatoriodda2.DTO.promedioContenidoDTO;
import com.example.obligatoriodda2.Entity.ContenidoEntity;
import com.example.obligatoriodda2.Entity.ReproduccionEntity;
import com.example.obligatoriodda2.Entity.UsuarioEntity;
import com.example.obligatoriodda2.Entity.UsuarioEstandarEntity;
import com.example.obligatoriodda2.Entity.UsuarioPremiumEntity;
import com.example.obligatoriodda2.Repository.contenidoRepository;
import com.example.obligatoriodda2.Repository.reproduccionRepository;
import com.example.obligatoriodda2.Repository.usuarioRepository;

@Service
public class reportesServiceImpl implements reportesService {

    @Autowired
    private reproduccionRepository repoReprod;

    @Autowired
    private usuarioRepository usuarioRepo;

    @Autowired
    private contenidoRepository repoCont;

    static ArrayList<ReproduccionEntity> listaReproducciones = new ArrayList<>();
    static ArrayList<ContenidoEntity> listaContenidos = new ArrayList<>();
    static ArrayList<UsuarioEntity> listaUsuarios = new ArrayList<>();

    @Autowired
    public void initList() {
        sincronizarListas();
    }

    private void sincronizarListas() {
        listaReproducciones.clear();
        listaContenidos.clear();
        listaUsuarios.clear();

        listaReproducciones.addAll(repoReprod.findAll());
        listaContenidos.addAll(repoCont.findAll());
        listaUsuarios.addAll(usuarioRepo.findAll());
    }

    @Override
    public ResponseEntity<?> ListarContXNReprod() {
        sincronizarListas();

        ArrayList<contenidoReprodDTO> resultado = new ArrayList<>();

        for (ContenidoEntity contenido : listaContenidos) {
            int contador = 0;
            for (ReproduccionEntity reprod : listaReproducciones) {
                if (reprod.getContenido().getId() == contenido.getId()) {
                    contador++;
                }
            }
            if (contador > 1) {
                resultado.add(new contenidoReprodDTO(contenido, contador));
            }
        }

        return ResponseEntity.ok(resultado);
    }

    @Override
    public ResponseEntity<?> UsuariosXFechaReg(LocalDate fecha) {
        sincronizarListas();

        ArrayList<UsuarioEntity> resultado = new ArrayList<>();
        for (UsuarioEntity usuario : listaUsuarios) {
            if ((usuario instanceof UsuarioEstandarEntity || usuario instanceof UsuarioPremiumEntity)
                    && usuario.getFechaRegistro().isEqual(fecha)) {
                resultado.add(usuario);
            }
        }

        return ResponseEntity.ok(resultado);
    }

    @Override
    public ResponseEntity<?> ReproduccionesXUsuario(int idUsuario) {
        sincronizarListas();

        ArrayList<ReproduccionEntity> resultado = new ArrayList<>();
        for (ReproduccionEntity repro : listaReproducciones) {
            if (repro.getUsuario().getId() == idUsuario) {
                resultado.add(repro);
            }
        }

        return ResponseEntity.ok(resultado);
    }

    @Override
    public ResponseEntity<?> PromedioCalificacion(int idContenido) {
        sincronizarListas();

        ContenidoEntity contenido = null;
        for (ContenidoEntity c : listaContenidos) {
            if (c.getId() == idContenido) {
                contenido = c;
                break;
            }
        }

        if (contenido == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No existe un contenido con ese id");
        }

        int suma = 0;
        int contador = 0;

        for (ReproduccionEntity repro : listaReproducciones) {
            if (repro.getContenido().getId() == idContenido) {
                suma += repro.getCalificacion();
                contador++;
            }
        }

        double promedio = (contador == 0) ? 0 : (double) suma / contador;
        promedioContenidoDTO contDto = new promedioContenidoDTO(contenido.getTitulo(), promedio);

        return ResponseEntity.ok(contDto);
    }

    @Override
    public ResponseEntity<?> ContenidosXFecha(LocalDate fecha) {
        sincronizarListas();

        ArrayList<contenidoReprodFechaDTO> resultado = new ArrayList<>();

        for (ReproduccionEntity repro : listaReproducciones) {
            if (repro.getFechaHora().toLocalDate().isEqual(fecha)) {
                ContenidoEntity cont = repro.getContenido();
                resultado.add(new contenidoReprodFechaDTO(cont.getTitulo(), repro.getFechaHora().toLocalDate()));
            }
        }

        return ResponseEntity.ok(resultado);
    }
}


