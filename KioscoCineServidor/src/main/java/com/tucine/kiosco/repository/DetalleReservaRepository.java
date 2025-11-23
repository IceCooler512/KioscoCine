package com.tucine.kiosco.repository;

import com.tucine.kiosco.model.DetalleReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DetalleReservaRepository extends JpaRepository<DetalleReserva, Integer> {

    /**
     * ¡Consulta Avanzada!
     * Usamos JPQL (el "SQL" de JPA) para buscar en objetos.
     * "dr.reserva.funcion.funcionID" es como navegar por las relaciones
     * que definimos en las entidades.
     *
     * Esto nos da todos los detalles (asientos) que pertenecen a una función específica.
     */
    @Query("SELECT dr FROM DetalleReserva dr WHERE dr.reserva.funcion.funcionID = :funcionID")
    List<DetalleReserva> findAsientosOcupadosPorFuncion(int funcionID);
}