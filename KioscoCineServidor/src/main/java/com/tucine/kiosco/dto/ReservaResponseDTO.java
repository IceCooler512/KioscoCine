package com.tucine.kiosco.dto;

// DTO para devolver la respuesta de una reserva exitosa
public class ReservaResponseDTO {

    private int reservaIDGenerada;
    private String mensaje;

    public ReservaResponseDTO(int reservaIDGenerada, String mensaje) {
        this.reservaIDGenerada = reservaIDGenerada;
        this.mensaje = mensaje;
    }

    // Getters y Setters
    // (Genera todos con Alt + Insert)

    public int getReservaIDGenerada() {
        return reservaIDGenerada;
    }

    public void setReservaIDGenerada(int reservaIDGenerada) {
        this.reservaIDGenerada = reservaIDGenerada;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}