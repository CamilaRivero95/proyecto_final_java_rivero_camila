package com.javafinal.talentotech.service;

import com.javafinal.talentotech.dto.ProductoResponseDTO; 
import com.javafinal.talentotech.entity.Producto;
import java.util.List;

public interface ProductoService {
    

    List<ProductoResponseDTO> listar(); 
    
  
    Producto buscarPorId(Long id);
    Producto guardar(Producto producto);
    Producto actualizar(Long id, Producto producto);
    void eliminar(Long id);
}