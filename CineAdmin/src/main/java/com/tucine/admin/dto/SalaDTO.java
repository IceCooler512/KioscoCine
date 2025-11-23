package com.tucine.admin.dto;

public class SalaDTO {
    private int salaID;
    private String nombre;

    // Getters, Setters y Constructor completo
    public SalaDTO() {
    }

    public SalaDTO(int salaID, String nombre) {
        this.salaID = salaID;
        this.nombre = nombre;
    }

    public int getSalaID() {
        return salaID;
    }

    public void setSalaID(int salaID) {
        this.salaID = salaID;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}