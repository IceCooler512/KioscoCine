package com.tucine.kiosco.model;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "Tarifas")
public class Tarifa {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TarifaID") private int tarifaID;
    @Column(name = "Nombre") private String nombre;
    @Column(name = "Precio") private BigDecimal precio;

    // Getters y Setters (omito para ahorrar espacio, genéralos con Alt+Insert)

    public int getTarifaID() {
        return tarifaID;
    }

    public void setTarifaID(int tarifaID) {
        this.tarifaID = tarifaID;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }
}