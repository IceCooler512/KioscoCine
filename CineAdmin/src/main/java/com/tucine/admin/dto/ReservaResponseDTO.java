package com.tucine.admin.dto;

public class ReservaResponseDTO {
    private int reservaIDGenerada;
    private String mensaje;

    public ReservaResponseDTO() {
    }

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