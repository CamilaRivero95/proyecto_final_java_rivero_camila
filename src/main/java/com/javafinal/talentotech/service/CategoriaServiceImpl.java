package com.javafinal.talentotech.service;

import com.javafinal.talentotech.entity.Categoria;
import com.javafinal.talentotech.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoriaServiceImpl implements CategoriaService {

    private final CategoriaRepository repo;

    public CategoriaServiceImpl(CategoriaRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Categoria> listar() {
       
        return repo.findAll();
    }

    @Override
    public Categoria buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Categoria guardar(Categoria categoria) {
        return repo.save(categoria);
    }

    @Override
    public Categoria actualizar(Long id, Categoria nueva) {
        return repo.findById(id).map(c -> {
            c.setNombre(nueva.getNombre());
            return repo.save(c);
        }).orElse(null);
    }

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}