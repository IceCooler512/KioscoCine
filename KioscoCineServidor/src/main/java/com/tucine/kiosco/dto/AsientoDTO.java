package com.tucine.kiosco.dto;

public class AsientoDTO {

    private int asientoID;
    private String fila;
    private int numero;
    private String estado; // "Libre" u "Ocupado"

    // Constructor para mapeo fácil
    public AsientoDTO(int asientoID, String fila, int numero, String estado) {
        this.asientoID = asientoID;
        this.fila = fila;
        this.numero = numero;
        this.estado = estado;
    }

    // Getters y Setters
    // (Genera todos con Alt + Insert)


    public int getAsientoID() {
        return asientoID;
    }

    public void setAsientoID(int asientoID) {
        this.asientoID = asientoID;
    }

    public String getFila() {
        return fila;
    }

    public void setFila(String fila) {
        this.fila = fila;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}