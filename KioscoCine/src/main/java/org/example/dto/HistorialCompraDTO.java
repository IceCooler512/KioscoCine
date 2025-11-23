package org.example.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class HistorialCompraDTO {
    private int reservaID;
    private String tituloPelicula;
    private LocalDateTime fechaHoraFuncion;
    private int cantidadBoletos;
    private BigDecimal totalPagado;

    public HistorialCompraDTO() {
    }

    public HistorialCompraDTO(int reservaID, String tituloPelicula, LocalDateTime fechaHoraFuncion, int cantidadBoletos, BigDecimal totalPagado) {
        this.reservaID = reservaID;
        this.tituloPelicula = tituloPelicula;
        this.fechaHoraFuncion = fechaHoraFuncion;
        this.cantidadBoletos = cantidadBoletos;
        this.totalPagado = totalPagado;
    }

    // Getters y Setters (Alt + Insert)

    public int getReservaID() {
        return reservaID;
    }

    public void setReservaID(int reservaID) {
        this.reservaID = reservaID;
    }

    public String getTituloPelicula() {
        return tituloPelicula;
    }

    public void setTituloPelicula(String tituloPelicula) {
        this.tituloPelicula = tituloPelicula;
    }

    public LocalDateTime getFechaHoraFuncion() {
        return fechaHoraFuncion;
    }

    public void setFechaHoraFuncion(LocalDateTime fechaHoraFuncion) {
        this.fechaHoraFuncion = fechaHoraFuncion;
    }

    public int getCantidadBoletos() {
        return cantidadBoletos;
    }

    public void setCantidadBoletos(int cantidadBoletos) {
        this.cantidadBoletos = cantidadBoletos;
    }

    public BigDecimal getTotalPagado() {
        return totalPagado;
    }

    public void setTotalPagado(BigDecimal totalPagado) {
        this.totalPagado = totalPagado;
    }
}