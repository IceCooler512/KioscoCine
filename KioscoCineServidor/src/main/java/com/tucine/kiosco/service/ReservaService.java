package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.HistorialCompraDTO;
import com.tucine.kiosco.dto.ReservaRequestDTO;
import com.tucine.kiosco.dto.ReservaResponseDTO;

import java.util.List;

public interface ReservaService {

    /**
     * Procesa una nueva solicitud de reserva llamando al Stored Procedure.
     * @param request La solicitud de reserva del cliente.
     * @return Un DTO con el ID de la reserva creada.
     */
    ReservaResponseDTO crearReserva(ReservaRequestDTO request);

    List<HistorialCompraDTO> getHistorialUsuario(int usuarioID);

    // Retorna un mensaje de éxito o lanza excepción si falla
    String validarIngreso(int reservaID);
}