package com.example.obligatoriodda2.Services;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.obligatoriodda2.Entity.UsuarioEstandarEntity;
import com.example.obligatoriodda2.Repository.usuarioEstandarRepository;

@Service
public class usuarioEstandarServiceImpl implements usuarioEstandarService {

    @Autowired
    private usuarioEstandarRepository repo;

    static ArrayList<UsuarioEstandarEntity> listaUsuariosEstandar = new ArrayList<>();

    @Autowired
    public void initList() {
        sincronizarLista();
    }

    private void sincronizarLista() {
        listaUsuariosEstandar.clear();
        listaUsuariosEstandar.addAll(repo.findAll());
    }

    @Override
    public ResponseEntity<ArrayList<UsuarioEstandarEntity>> getAll() {
        sincronizarLista();
        return ResponseEntity.ok().body(listaUsuariosEstandar);
    }

    @Override
    public ResponseEntity<?> postUsuarioEstandar(UsuarioEstandarEntity usuarioEstandar) {
        UsuarioEstandarEntity creado = repo.save(usuarioEstandar);
        sincronizarLista();
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<UsuarioEstandarEntity> getUsuarioEstandar(int id) {

        sincronizarLista();

        UsuarioEstandarEntity usuarioRetorno = null;

        for (UsuarioEstandarEntity usuario : listaUsuariosEstandar) {
            if (usuario.getId() == id) {
                usuarioRetorno = usuario;
                break;
            }
        }

        if (usuarioRetorno == null) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(usuarioRetorno, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> modificarUsuarioEstandar(int id, UsuarioEstandarEntity usuarioEstandar) {

        sincronizarLista();

        boolean modifico = false;

        for (UsuarioEstandarEntity usuarioEntity : listaUsuariosEstandar) {
            if (usuarioEntity.getId() == id) {

                usuarioEntity.setNombreCompleto(usuarioEstandar.getNombreCompleto());
                usuarioEntity.setEmail(usuarioEstandar.getEmail());
                usuarioEntity.setFechaRegistro(usuarioEstandar.getFechaRegistro());

                repo.save(usuarioEntity);

                modifico = true;
                break;
            }
        }

        sincronizarLista();

        if (modifico) {
            return new ResponseEntity<>("Usuario modificado con éxito", HttpStatus.OK);
        }

        return new ResponseEntity<>("Usuario no encontrado", HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<String> eliminarUsuarioEstandar(int id) {

        sincronizarLista();

        boolean eliminado = false;

        for (UsuarioEstandarEntity usuarioEntity : listaUsuariosEstandar) {
            if (usuarioEntity.getId() == id) {
                repo.deleteById(id);
                eliminado = true;
                break;
            }
        }

        sincronizarLista();

        if (eliminado) {
            return new ResponseEntity<>("Usuario eliminado con éxito", HttpStatus.ACCEPTED);
        } else {
            return new ResponseEntity<>("Usuario no encontrado", HttpStatus.NOT_FOUND);
        }
    }
}

