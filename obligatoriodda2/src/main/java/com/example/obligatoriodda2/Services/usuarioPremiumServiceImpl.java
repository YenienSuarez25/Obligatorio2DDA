package com.example.obligatoriodda2.Services;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.obligatoriodda2.Entity.UsuarioPremiumEntity;
import com.example.obligatoriodda2.Repository.usuarioPremiumRepository;

@Service
public class usuarioPremiumServiceImpl implements usuarioPremiumService {

    @Autowired
    private usuarioPremiumRepository repo;

    static ArrayList<UsuarioPremiumEntity> listaUsuariosPremium = new ArrayList<>();

    @Autowired
    public void initList() {
        sincronizarLista();
    }

    private void sincronizarLista() {
        listaUsuariosPremium.clear();
        listaUsuariosPremium.addAll(repo.findAll());
    }

    @Override
    public ResponseEntity<ArrayList<UsuarioPremiumEntity>> getAll() {
        sincronizarLista();
        return ResponseEntity.ok().body(listaUsuariosPremium);
    }

    @Override
    public ResponseEntity<?> postUsuarioPremium(UsuarioPremiumEntity usuarioPremium) {
        UsuarioPremiumEntity creado = repo.save(usuarioPremium);
        sincronizarLista();
        return new ResponseEntity<>(creado, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<UsuarioPremiumEntity> getUsuarioPremium(int id) {
        sincronizarLista();

        UsuarioPremiumEntity usuarioRetorno = null;

        for (UsuarioPremiumEntity usuario : listaUsuariosPremium) {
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
    public ResponseEntity<?> modificarUsuarioPremium(int id, UsuarioPremiumEntity usuarioPremium) {
        sincronizarLista();

        boolean modifico = false;

        for (UsuarioPremiumEntity usuarioEntity : listaUsuariosPremium) {
            if (usuarioEntity.getId() == id) {
                usuarioEntity.setNombreCompleto(usuarioPremium.getNombreCompleto());
                usuarioEntity.setEmail(usuarioPremium.getEmail());
                usuarioEntity.setFechaRegistro(usuarioPremium.getFechaRegistro());
                usuarioEntity.setFechaInicio(usuarioPremium.getFechaInicio());

                repo.save(usuarioEntity);
                modifico = true;
                break;
            }
        }

        sincronizarLista();

        if (modifico) {
            return new ResponseEntity<>("Usuario Premium modificado con éxito", HttpStatus.OK);
        }

        return new ResponseEntity<>("Usuario Premium no encontrado", HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<String> eliminarUsuarioPremium(int id) {
        sincronizarLista();

        boolean eliminado = false;

        for (UsuarioPremiumEntity usuarioEntity : listaUsuariosPremium) {
            if (usuarioEntity.getId() == id) {
                repo.deleteById(id);
                eliminado = true;
                break;
            }
        }

        sincronizarLista();

        if (eliminado) {
            return new ResponseEntity<>("Usuario Premium eliminado con éxito", HttpStatus.ACCEPTED);
        } else {
            return new ResponseEntity<>("Usuario Premium no encontrado", HttpStatus.NOT_FOUND);
        }
    }
}

