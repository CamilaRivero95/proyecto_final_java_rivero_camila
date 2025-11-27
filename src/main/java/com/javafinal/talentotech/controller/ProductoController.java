package com.javafinal.talentotech.controller;

import com.javafinal.talentotech.dto.ProductoResponseDTO;
import com.javafinal.talentotech.entity.Producto;
import com.javafinal.talentotech.service.ProductoService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin("*")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) { this.service = service; }

    @GetMapping
    public List<ProductoResponseDTO> listar() { 
        return service.listar(); 
    }

    @GetMapping("/{id}")
    public Producto obtener(@PathVariable Long id) {
        Producto p = service.buscarPorId(id);
        if (p == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado");
        return p;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Producto crear(@RequestBody Producto producto) { return service.guardar(producto); }

    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable Long id, @RequestBody Producto producto) {
        return service.actualizar(id, producto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) { service.eliminar(id); }
}