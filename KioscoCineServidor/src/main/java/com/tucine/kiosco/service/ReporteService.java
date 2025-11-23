package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.ReporteVentasDTO;
import com.tucine.kiosco.repository.ReporteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

@Service
public class ReporteService {

    @Autowired
    private ReporteRepository reporteRepository;

    public List<ReporteVentasDTO> getVentas(String periodo) {
        LocalDateTime inicio;
        LocalDateTime fin = LocalDateTime.now(); // Hasta ahora mismo

        switch (periodo.toUpperCase()) {
            case "HOY":
                // Desde hoy a las 00:00:00
                inicio = LocalDate.now().atStartOfDay();
                break;
            case "MES":
                // Desde el día 1 del mes actual a las 00:00:00
                inicio = LocalDate.now().with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay();
                break;
            default: // "TOTAL" o cualquier otro
                // Desde el año 2000 (o el inicio de los tiempos para el sistema)
                inicio = LocalDateTime.of(2000, 1, 1, 0, 0);
                break;
        }

        return reporteRepository.obtenerVentasPorRangoFechas(inicio, fin);
    }
}