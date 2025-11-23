package com.tucine.kiosco.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Salas")
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SalaID")
    private int salaID;

    @Column(name = "Nombre", nullable = false)
    private String nombre;

    @Column(name = "Tipo")
    private String tipo;

    // Constructor vacío
    public Sala() {
    }

    // Getters y Setters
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}