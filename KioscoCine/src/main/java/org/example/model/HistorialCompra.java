package org.example.model;

import java.time.LocalDateTime;

// Esta clase no es una tabla, es un "contenedor"
// para el resultado de una consulta SQL compleja.
public class HistorialCompra {

    private int reservaID;
    private String tituloPelicula;
    private LocalDateTime fechaHoraFuncion;
    private int cantidadBoletos;
    private double totalPagado;

    // Constructor vacío
    public HistorialCompra() {
    }

    // Getters y Setters
    // (Puedes generarlos automáticamente en IntelliJ: Alt + Insert)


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

    public double getTotalPagado() {
        return totalPagado;
    }

    public void setTotalPagado(double totalPagado) {
        this.totalPagado = totalPagado;
    }
}