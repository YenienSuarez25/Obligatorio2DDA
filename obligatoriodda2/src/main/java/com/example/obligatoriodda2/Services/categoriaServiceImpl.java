package com.example.obligatoriodda2.Services;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.obligatoriodda2.Entity.CategoriaEntity;
import com.example.obligatoriodda2.Repository.categoriaRepository;

@Service
public class categoriaServiceImpl implements categoriaService {

    @Autowired
    private categoriaRepository repo;

    static ArrayList<CategoriaEntity> listaCategorias = new ArrayList<>();
    @Autowired
    public void initList() {
        sincronizarLista();
    }

    private void sincronizarLista() {
        listaCategorias.clear();
        listaCategorias.addAll(repo.findAll());
    }

    @Override
    public ResponseEntity<ArrayList<CategoriaEntity>> getAll() {
        sincronizarLista();
        return ResponseEntity.ok().body(listaCategorias);
    }

    @Override
    public ResponseEntity<?> postCategoria(CategoriaEntity categoria) {

        CategoriaEntity creada = repo.save(categoria);
        sincronizarLista();

        return new ResponseEntity<>(creada, HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<CategoriaEntity> getCategoria(int id) {

        sincronizarLista();

        CategoriaEntity categoriaRetorno = null;

        for (CategoriaEntity categoria : listaCategorias) {
            if (categoria.getId() == id) {
                categoriaRetorno = categoria;
                break;
            }
        }

        if (categoriaRetorno == null) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(categoriaRetorno, HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> modificarCategoria(int id, CategoriaEntity categoria) {
        sincronizarLista();
        CategoriaEntity catNuevo = null;

        for (CategoriaEntity categoriaEntity : listaCategorias) {
            if (categoriaEntity.getId() == id) {
                categoriaEntity.setNombre(categoria.getNombre());
                catNuevo = repo.save(categoriaEntity);
                break;
            }
        }

        sincronizarLista();

        if (catNuevo != null) {
            return new ResponseEntity<>("Categoria modificada con éxito", HttpStatus.OK);
        }

        return new ResponseEntity<>("Categoria no encontrada", HttpStatus.NOT_FOUND);
    }

    @Override
    public ResponseEntity<String> eliminarCategoria(int id) {

        sincronizarLista();

        boolean eliminado = false;

        for (CategoriaEntity categoriaEntity : listaCategorias) {
            if (categoriaEntity.getId() == id) {
                repo.deleteById(id);
                eliminado = true;
                break;
            }
        }

        sincronizarLista();

        if (eliminado) {
            return new ResponseEntity<>("Categoria eliminada con éxito", HttpStatus.ACCEPTED);
        }

        return new ResponseEntity<>("Categoria no encontrada", HttpStatus.NOT_FOUND);
    }
}
