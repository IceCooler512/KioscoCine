package com.tucine.kiosco.dto;

// Un DTO simple para transferir solo los datos necesarios
// de una película al cliente.
public class PeliculaDTO {

    private int peliculaID;
    private String titulo;
    private String sinopsis;
    private String clasificacion;
    private int duracionMinutos;
    private String rutaPoster;
    private String estado;

    // Constructor vacío
    public PeliculaDTO() {
    }

    // Constructor para mapeo fácil
    public PeliculaDTO(int peliculaID, String titulo, String sinopsis, String clasificacion, int duracionMinutos, String rutaPoster, String estado) {
        this.peliculaID = peliculaID;
        this.titulo = titulo;
        this.sinopsis = sinopsis;
        this.clasificacion = clasificacion;
        this.duracionMinutos = duracionMinutos;
        this.rutaPoster = rutaPoster;
        this.estado = estado;
    }

    // Getters y Setters
    // (Genera todos con Alt + Insert)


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