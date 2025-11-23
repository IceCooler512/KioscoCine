package com.tucine.kiosco.repository;

import com.tucine.kiosco.model.ProductoGolosina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoGolosinaRepository extends JpaRepository<ProductoGolosina, Integer> {
    // No necesitamos métodos personalizados por ahora.
    // findAll() (que ya está heredado) es suficiente.
}