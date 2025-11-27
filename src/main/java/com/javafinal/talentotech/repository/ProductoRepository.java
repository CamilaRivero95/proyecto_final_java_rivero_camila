package com.javafinal.talentotech.repository;

import com.javafinal.talentotech.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}