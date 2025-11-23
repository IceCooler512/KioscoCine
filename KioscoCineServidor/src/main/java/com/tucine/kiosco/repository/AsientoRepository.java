package com.tucine.kiosco.repository;

import com.tucine.kiosco.model.Asiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AsientoRepository extends JpaRepository<Asiento, Integer> {

    // Spring crea: "SELECT * FROM Asientos WHERE SalaID = ?"
    List<Asiento> findBySalaID(int salaID);
}