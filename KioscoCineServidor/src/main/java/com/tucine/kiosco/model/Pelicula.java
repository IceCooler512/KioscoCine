package com.tucine.kiosco.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Peliculas")
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PeliculaID")
    private int peliculaID;

    @Column(name = "Titulo", nullable = false)
    private String titulo;

    @Column(name = "Sinopsis")
    private String sinopsis;

    @Column(name = "Clasificacion")
    private String clasificacion;

    @Column(name = "DuracionMinutos")
    private int duracionMinutos;

    @Column(name = "RutaPoster")
    private String rutaPoster;

    @Column(name = "Estado", nullable = false)
    private String estado;

    // Constructor vacío
    public Pelicula() {
    }

    // Getters y Setters
    public int getPeliculaID() {
        return peliculaID;
    }

    public void setPeliculaID(int peliculaID) {
        this.peliculaID = peliculaID;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public String getRutaPoster() {
        return rutaPoster;
    }

    public void setRutaPoster(String rutaPoster) {
        this.rutaPoster = rutaPoster;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}