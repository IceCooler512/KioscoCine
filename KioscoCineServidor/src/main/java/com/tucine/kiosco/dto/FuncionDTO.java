package com.tucine.kiosco.dto;

import java.time.LocalDateTime;

public class FuncionDTO {

    private int funcionID;
    private LocalDateTime fechaHoraInicio;

    // Dato combinado (de la tabla Sala)
    private String nombreSala;

    // Constructor para mapeo fácil
    public FuncionDTO(int funcionID, LocalDateTime fechaHoraInicio, String nombreSala) {
        this.funcionID = funcionID;
        this.fechaHoraInicio = fechaHoraInicio;
        this.nombreSala = nombreSala;
    }

    // Getters y Setters
    // (Genera todos con Alt + Insert)

    public int getFuncionID() {
        return funcionID;
    }

    public void setFuncionID(int funcionID) {
        this.funcionID = funcionID;
    }

    public LocalDateTime getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public String getNombreSala() {
        return nombreSala;
    }

    public void setNombreSala(String nombreSala) {
        this.nombreSala = nombreSala;
    }
}