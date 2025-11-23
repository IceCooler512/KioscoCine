package com.tucine.kiosco.repository;

import com.tucine.kiosco.model.Funcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FuncionRepository extends JpaRepository<Funcion, Integer> {

    // Spring crea: "SELECT * FROM Funciones WHERE PeliculaID = ?"
    @Query("SELECT f FROM Funcion f WHERE f.peliculaID = :peliculaID AND f.fechaHoraInicio > CURRENT_TIMESTAMP ORDER BY f.fechaHoraInicio ASC")
    List<Funcion> findProximasFunciones(int peliculaID);
}