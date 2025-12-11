package com.example.obligatoriodda2.Services;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.obligatoriodda2.Entity.ContenidoEntity;
import com.example.obligatoriodda2.Repository.contenidoRepository;

@Service
public class contenidoServiceImpl implements contenidoService {

    @Autowired
    private contenidoRepository repo;

    static ArrayList<ContenidoEntity> listaContenidos = new ArrayList<>();

    @Autowired
    public void initList() {
        sincronizarLista();
    }

    private void sincronizarLista() {
        listaContenidos.clear();
        listaContenidos.addAll(repo.findAll());
    }

    @Override
    public ResponseEntity<ArrayList<ContenidoEntity>> getAll() {
        sincronizarLista();
        return ResponseEntity.ok().body(listaContenidos);
    }

    @Override
    public ResponseEntity<?> postContenido(ContenidoEntity contenido) {
        ContenidoEntity creado = repo.save(contenido);
        sincronizarLista();
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ContenidoEntity> getContenido(int id) {

        sincronizarLista();

        ContenidoEntity contenidoRetorno = null;

        for (ContenidoEntity contenido : listaContenidos) {
            if (contenido.getId() == id) {
                contenidoRetorno = contenido;
                break;
            }
        }

        if (contenidoRetorno == null) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(contenidoRetorno, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> modificarContenido(int id, ContenidoEntity contenido) {

        sincronizarLista();

        boolean modifico = false;

        for (ContenidoEntity contenidoEntity : listaContenidos) {
            if (contenidoEntity.getId() == id) {

                contenidoEntity.setTitulo(contenido.getTitulo());
                contenidoEntity.setDescripcion(contenido.getDescripcion());
                contenidoEntity.setCategoria(contenido.getCategoria());
                contenidoEntity.setDuracion(contenido.getDuracion());
                contenidoEntity.setFechaEstreno(contenido.getFechaEstreno());
                contenidoEntity.setPrecio(contenido.getPrecio());
                contenidoEntity.setImagen(contenido.getImagen());
                contenidoEntity.setExclusivo(contenido.getExclusivo());

                repo.save(contenidoEntity);

                modifico = true;
                break;
            }
        }

        sincronizarLista();

        if (modifico) {
            return new ResponseEntity<>("Contenido Modficado con exito", HttpStatus.OK);
        }

        return new ResponseEntity<>("Contenido no encontrado", HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<String> eliminarContenido(int id) {

        sincronizarLista();

        boolean eliminado = false;

        for (ContenidoEntity contenidoEntity : listaContenidos) {
            if (contenidoEntity.getId() == id) {
                repo.deleteById(id);
                eliminado = true;
                break;
            }
        }

        sincronizarLista();

        if (eliminado) {
            return new ResponseEntity<>("Contenido Eliminado con exito", HttpStatus.ACCEPTED);
        } else {
            return new ResponseEntity<>("Contenido No encontrado", HttpStatus.NOT_FOUND);
        }
    }
}
