package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.FuncionDTO;
import com.tucine.kiosco.dto.FuncionRequestDTO;

import java.util.List;

public interface FuncionService {

    /**
     * Obtiene todos los horarios (funciones) disponibles para una película.
     * @param peliculaID El ID de la película.
     * @return Una lista de DTOs de funciones (con el nombre de la sala).
     */
    List<FuncionDTO> getFuncionesPorPelicula(int peliculaID);

    FuncionDTO crearFuncion(FuncionRequestDTO request);
}