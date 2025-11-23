package com.tucine.kiosco.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

// DTO para recibir la solicitud de reserva
public class ReservaRequestDTO {

    // (En un sistema seguro, obtendríamos esto de un token,
    // pero por ahora el cliente lo enviará)
    private int usuarioID;

    private int funcionID;
    private BigDecimal totalPagado;

    // Lista de IDs de los asientos seleccionados
    private Map<Integer, BigDecimal> asientosConPrecio; // ID -> Precio

    // Mapa de Golosinas (ProductoID -> Cantidad)
    private Map<Integer, Integer> golosinas;

    // Getters y Setters
    // (Genera todos con Alt + Insert)

    public int getUsuarioID() {
        return usuarioID;
    }

    public void setUsuarioID(int usuarioID) {
        this.usuarioID = usuarioID;
    }

    public int getFuncionID() {
        return funcionID;
    }

    public void setFuncionID(int funcionID) {
        this.funcionID = funcionID;
    }

    public BigDecimal getTotalPagado() {
        return totalPagado;
    }

    public void setTotalPagado(BigDecimal totalPagado) {
        this.totalPagado = totalPagado;
    }

    public Map<Integer, BigDecimal> getAsientosConPrecio() {
        return asientosConPrecio;
    }

    public void setAsientosConPrecio(Map<Integer, BigDecimal> asientosConPrecio) {
        this.asientosConPrecio = asientosConPrecio;
    }

    public Map<Integer, Integer> getGolosinas() {
        return golosinas;
    }

    public void setGolosinas(Map<Integer, Integer> golosinas) {
        this.golosinas = golosinas;
    }
}