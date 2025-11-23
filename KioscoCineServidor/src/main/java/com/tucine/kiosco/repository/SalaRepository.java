package com.tucine.kiosco.repository;

import com.tucine.kiosco.model.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SalaRepository extends JpaRepository<Sala, Integer> {

    // Por ahora, no necesitamos métodos personalizados.
    // JpaRepository ya nos da "findById(int id)",
    // que es exactamente lo que el FuncionService necesita.

}