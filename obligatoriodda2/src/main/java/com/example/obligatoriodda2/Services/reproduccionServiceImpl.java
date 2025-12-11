package com.example.obligatoriodda2.Services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.obligatoriodda2.DTO.reproduccionDTO;
import com.example.obligatoriodda2.Entity.ContenidoEntity;
import com.example.obligatoriodda2.Entity.ReproduccionEntity;
import com.example.obligatoriodda2.Entity.UsuarioEntity;
import com.example.obligatoriodda2.Entity.UsuarioPremiumEntity;
import com.example.obligatoriodda2.Repository.contenidoRepository;
import com.example.obligatoriodda2.Repository.reproduccionRepository;
import com.example.obligatoriodda2.Repository.usuarioRepository;

@Service
public class reproduccionServiceImpl implements reproduccionService {

    @Autowired
    private reproduccionRepository repo;

    @Autowired
    private usuarioRepository usuarioRepo;

    @Autowired
    private contenidoRepository contenidoRepo;

    static ArrayList<ReproduccionEntity> listaReproducciones = new ArrayList<>();

    @Autowired
    public void initList() {
        sincronizarLista();
    }

    private void sincronizarLista() {
        listaReproducciones.clear();
        listaReproducciones.addAll(repo.findAll());
    }

    @Override
    public ResponseEntity<ArrayList<ReproduccionEntity>> getAll() {
        sincronizarLista();
        return ResponseEntity.ok().body(listaReproducciones);
    }

    @Override
    public ResponseEntity<?> postReproduccion(reproduccionDTO dto) {
        List<UsuarioEntity> listaUsuarios = usuarioRepo.findAll();
        List<ContenidoEntity> listaContenidos = contenidoRepo.findAll();

        UsuarioEntity usuarioEncontrado = null;
        ContenidoEntity contenidoEncontrado = null;

        for (UsuarioEntity usuario : listaUsuarios) {
            if (usuario.getId() == dto.getUsuarioId()) {
                usuarioEncontrado = usuario;
                break;
            }
        }

        for (ContenidoEntity contenido : listaContenidos) {
            if (contenido.getId() == dto.getContenidoId()) {
                contenidoEncontrado = contenido;
                break;
            }
        }

        if (usuarioEncontrado == null || contenidoEncontrado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuario o contenido no encontrado");
        }

        if (contenidoEncontrado.getExclusivo() && !(usuarioEncontrado instanceof UsuarioPremiumEntity)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Contenido exclusivo. Se requiere usuario premium.");
        }

        ReproduccionEntity reproduccion = new ReproduccionEntity();
        reproduccion.setUsuario(usuarioEncontrado);
        reproduccion.setContenido(contenidoEncontrado);
        reproduccion.setDuracionReproducida(dto.getDuracionReproducida());
        reproduccion.setCalificacion(dto.getCalificacion());
        reproduccion.setFechaHora(dto.getFechaHora());

        ReproduccionEntity creado = repo.save(reproduccion);
        sincronizarLista();

        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ReproduccionEntity> getReproduccion(int id) {
        sincronizarLista();

        ReproduccionEntity reproduccionRetorno = null;
        for (ReproduccionEntity r : listaReproducciones) {
            if (r.getId() == id) {
                reproduccionRetorno = r;
                break;
            }
        }

        if (reproduccionRetorno == null) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(reproduccionRetorno, HttpStatus.OK);
    }

    @Override
public ResponseEntity<?> modificarReproduccion(int id, reproduccionDTO dto) {
    sincronizarLista();

   List<UsuarioEntity> listaUsuarios = usuarioRepo.findAll();
        List<ContenidoEntity> listaContenidos = contenidoRepo.findAll();

        UsuarioEntity usuarioEncontrado = null;
        ContenidoEntity contenidoEncontrado = null;

        for (UsuarioEntity usuario : listaUsuarios) {
            if (usuario.getId() == dto.getUsuarioId()) {
                usuarioEncontrado = usuario;
                break;
            }
        }

        for (ContenidoEntity contenido : listaContenidos) {
            if (contenido.getId() == dto.getContenidoId()) {
                contenidoEncontrado = contenido;
                break;
            }
        }

    if (usuarioEncontrado == null || contenidoEncontrado == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuario o contenido no encontrado");
    }

    if (contenidoEncontrado.getExclusivo() && !(usuarioEncontrado instanceof UsuarioPremiumEntity)) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Contenido exclusivo. Se requiere usuario premium.");
    }

    boolean modifico = false;

    for (ReproduccionEntity r : listaReproducciones) {
        if (r.getId() == id) {
            r.setUsuario(usuarioEncontrado);
            r.setContenido(contenidoEncontrado);
            r.setDuracionReproducida(dto.getDuracionReproducida());
            r.setCalificacion(dto.getCalificacion());
            r.setFechaHora(dto.getFechaHora());

            repo.save(r);
            modifico = true;
            break;
        }
    }

    sincronizarLista();

    if (modifico) {
        return new ResponseEntity<>("Reproducción modificada con éxito", HttpStatus.OK);
    }

    return new ResponseEntity<>("Reproducción no encontrada", HttpStatus.NOT_FOUND);
}



    @Override
    public ResponseEntity<String> eliminarReproduccion(int id) {
        sincronizarLista();

        boolean eliminado = false;

        for (ReproduccionEntity r : listaReproducciones) {
            if (r.getId() == id) {
                repo.deleteById(id);
                eliminado = true;
                break;
            }
        }

        sincronizarLista();

        if (eliminado) {
            return new ResponseEntity<>("Reproducción eliminada con éxito", HttpStatus.ACCEPTED);
        } else {
            return new ResponseEntity<>("Reproducción no encontrada", HttpStatus.NOT_FOUND);
        }
    }
}

