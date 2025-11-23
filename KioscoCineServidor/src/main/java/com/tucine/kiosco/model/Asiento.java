package com.tucine.kiosco.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Asientos")
public class Asiento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AsientoID")
    private int asientoID;

    @Column(name = "SalaID", nullable = false)
    private int salaID;

    @Column(name = "Fila", nullable = false)
    private String fila;

    @Column(name = "Numero", nullable = false)
    private int numero;

    // ¡Importante! Este campo NO está en la base de datos.
    // @Transient le dice a JPA que ignore este campo
    // y no intente guardarlo en la tabla.
    // Lo usaremos en nuestra lógica de negocio (en DTOs).
    @Transient
    private String estado;

    // Constructor vacío
    public Asiento() {
    }

    // Getters y Setters
    public int getAsientoID() {
        return asientoID;
    }

    public void setAsientoID(int asientoID) {
        this.asientoID = asientoID;
    }

    public int getSalaID() {
        return salaID;
    }

    public void setSalaID(int salaID) {
        this.salaID = salaID;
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