package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.GolosinaDTO;
import java.util.List;

public interface GolosinaService {

    /**
     * Obtiene la lista de todos los productos de golosinas disponibles.
     * @return Una lista de DTOs de golosinas.
     */
    List<GolosinaDTO> getGolosinas();

    GolosinaDTO crearGolosina(GolosinaDTO golosinaDTO);

    // Añade este método
    GolosinaDTO agregarStock(int id, int cantidad);
}