package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.AsientoDTO;
import java.util.List;

public interface AsientoService {

    /**
     * Obtiene el mapa de asientos (libres y ocupados) para una función específica.
     * @param funcionID El ID de la función.
     * @return Una lista de DTOs de asientos con su estado.
     */
    List<AsientoDTO> getAsientosConEstado(int funcionID);
}