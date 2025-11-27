
package com.javafinal.talentotech.service;

import com.javafinal.talentotech.entity.Producto;
import com.javafinal.talentotech.entity.Categoria;
import com.javafinal.talentotech.repository.ProductoRepository;
import com.javafinal.talentotech.repository.CategoriaRepository;
import com.javafinal.talentotech.dto.ProductoResponseDTO;
import org.hibernate.Hibernate; 
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.stream.Collectors; 

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repo;
    private final CategoriaRepository categoriaRepo;

    public ProductoServiceImpl(ProductoRepository repo, CategoriaRepository categoriaRepo) {
        this.repo = repo;
        this.categoriaRepo = categoriaRepo;
    }

    

    @Override
    public Producto guardar(Producto producto) {
        if (producto.getCategoria() == null || producto.getCategoria().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Se requiere el ID de la categoría.");
        }

        Categoria categoria = categoriaRepo.findById(producto.getCategoria().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrada"));

        producto.setCategoria(categoria);
        return repo.save(producto);
    }

    @Override
    public Producto actualizar(Long id, Producto nuevo) {
        Producto p = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));

        p.setNombre(nuevo.getNombre());
        p.setPrecio(nuevo.getPrecio());
        p.setStock(nuevo.getStock());

        if (nuevo.getCategoria() == null || nuevo.getCategoria().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Se requiere el ID de la categoría.");
        }

        Categoria categoria = categoriaRepo.findById(nuevo.getCategoria().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Categoría no encontrada"));

        p.setCategoria(categoria);
        return repo.save(p);
    }

   

    @Override
    public List<ProductoResponseDTO> listar() { 
       
        List<Producto> productos = repo.findAll();
      
        productos.forEach(producto -> {
            Hibernate.initialize(producto.getCategoria());
        });
        
     
        return productos.stream()
                .map(ProductoResponseDTO::new)
                .collect(Collectors.toList());
    }

    @Override
    public Producto buscarPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

   

    @Override
    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}