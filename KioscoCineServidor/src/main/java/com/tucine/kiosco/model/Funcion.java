package com.tucine.kiosco.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Funciones")
public class Funcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FuncionID")
    private int funcionID;

    @Column(name = "PeliculaID", nullable = false)
    private int peliculaID;

    @Column(name = "SalaID", nullable = false)
    private int salaID;

    @Column(name = "FechaHoraInicio", nullable = false)
    private LocalDateTime fechaHoraInicio;

    // Campo transitorio para guardar el nombre de la sala
    // que obtendremos con un JOIN. JPA lo ignorará.
    @Transient
    private String nombreSala;

    @ManyToOne
    @JoinColumn(name = "PeliculaID", insertable = false, updatable = false)
    private Pelicula pelicula;

    // Constructor vacío
    public Funcion() {
    }

    // Getters y Setters
    public int getFuncionID() {
        return funcionID;
    }

    public void setFuncionID(int funcionID) {
        this.funcionID = funcionID;
    }

    public int getPeliculaID() {
        return peliculaID;
    }

    public void setPeliculaID(int peliculaID) {
        this.peliculaID = peliculaID;
    }

    public int getSalaID() {
        return salaID;
    }

    public void setSalaID(int salaID) {
        this.salaID = salaID;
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

    public Pelicula getPelicula() {
        return pelicula;
    }

    public void setPelicula(Pelicula pelicula) {
        this.pelicula = pelicula;
    }
}