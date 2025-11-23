package com.tucine.kiosco.repository;

import com.tucine.kiosco.dto.ReporteVentasDTO;
import com.tucine.kiosco.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReporteRepository extends JpaRepository<Reserva, Integer> {

    /**
     * Consulta JPQL para obtener ingresos por película.
     * Suma el total pagado agrupado por título de película.
     */
    @Query("SELECT new com.tucine.kiosco.dto.ReporteVentasDTO(p.titulo, SUM(r.totalPagado)) " +
            "FROM Reserva r " +
            "JOIN r.funcion f " +
            "JOIN f.pelicula p " +
            "WHERE r.estado = 'Confirmada' " +
            "GROUP BY p.titulo " +
            "ORDER BY SUM(r.totalPagado) DESC")
    List<ReporteVentasDTO> obtenerVentasPorPelicula();

    // Consulta filtrada por rango de fechas
    @Query("SELECT new com.tucine.kiosco.dto.ReporteVentasDTO(p.titulo, SUM(r.totalPagado)) " +
            "FROM Reserva r " +
            "JOIN r.funcion f " +
            "JOIN f.pelicula p " +
            "WHERE r.estado = 'Confirmada' " +
            "AND r.fechaCreacion BETWEEN :inicio AND :fin " + // <--- EL FILTRO NUEVO
            "GROUP BY p.titulo " +
            "ORDER BY SUM(r.totalPagado) DESC")
    List<ReporteVentasDTO> obtenerVentasPorRangoFechas(LocalDateTime inicio, LocalDateTime fin);
}