package com.tucine.kiosco.controller;

import com.tucine.kiosco.dto.ReporteVentasDTO;
import com.tucine.kiosco.service.ReporteService; // Usamos el servicio ahora
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/reportes")
public class ReporteController {

    @Autowired
    private ReporteService reporteService; // Inyectamos Servicio, no Repositorio

    /**
     * Endpoint mejorado.
     * Ejemplo: GET /api/reportes/ventas-pelicula?periodo=MES
     */
    @GetMapping("/ventas-pelicula")
    public ResponseEntity<List<ReporteVentasDTO>> getVentasPorPelicula(
            @RequestParam(name = "periodo", defaultValue = "TOTAL") String periodo) {

        return ResponseEntity.ok(reporteService.getVentas(periodo));
    }
}