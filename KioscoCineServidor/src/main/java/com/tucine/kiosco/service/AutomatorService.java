package com.tucine.kiosco.service;

import com.tucine.kiosco.model.Pelicula;
import com.tucine.kiosco.repository.FuncionRepository;
import com.tucine.kiosco.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AutomatorService {

    @Autowired private PeliculaRepository peliculaRepository;
    @Autowired private FuncionRepository funcionRepository;

    /**
     * Se ejecuta todos los días a las 00:01 AM.
     * Revisa si hay películas "Proximamente" que tengan función HOY.
     * Si sí, las pasa a "Cartelera".
     */
    @Scheduled(cron = "0 1 0 * * *") // Cron: Segundo 0, Minuto 1, Hora 0, Todos los días
    public void actualizarEstrenos() {
        System.out.println("--- EJECUTANDO TAREA AUTOMÁTICA DE ESTRENOS ---");

        List<Pelicula> proximas = peliculaRepository.findByEstado("Proximamente");

        for (Pelicula p : proximas) {
            // Verificar si tiene alguna función programada para hoy o antes (que ya debió estrenarse)
            // (Esto requiere una consulta count en el repositorio, lo simulamos aquí)
            boolean tieneFuncionHoy = funcionRepository.findAll().stream()
                    .anyMatch(f -> f.getPeliculaID() == p.getPeliculaID() &&
                            f.getFechaHoraInicio().toLocalDate().equals(LocalDate.now()));

            if (tieneFuncionHoy) {
                p.setEstado("Cartelera");
                peliculaRepository.save(p);
                System.out.println("ESTRENO AUTOMÁTICO: La película " + p.getTitulo() + " pasó a Cartelera.");
            }
        }
    }
}