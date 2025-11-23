package com.tucine.kiosco.repository;

import com.tucine.kiosco.model.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PeliculaRepository extends JpaRepository<Pelicula, Integer> {

    // Spring crea automáticamente: "SELECT * FROM Peliculas WHERE Estado = ?"
    List<Pelicula> findByEstado(String estado);
}