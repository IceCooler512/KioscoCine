package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.PeliculaDTO;
import java.util.List;

public interface PeliculaService {

    /**
     * Obtiene una lista de películas filtrando por su estado.
     * @param estado El estado a buscar (ej: "Cartelera", "Proximamente").
     * @return Una lista de DTOs de películas.
     */
    List<PeliculaDTO> getPeliculasPorEstado(String estado);

    // Añade esto a la interfaz
    PeliculaDTO crearPelicula(PeliculaDTO peliculaDTO);

    PeliculaDTO actualizarPelicula(int id, PeliculaDTO peliculaDTO);
    void eliminarPelicula(int id);
}