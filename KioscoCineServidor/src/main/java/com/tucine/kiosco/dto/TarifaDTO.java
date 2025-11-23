package com.tucine.kiosco.dto;
import java.math.BigDecimal;

public class TarifaDTO {
    private int tarifaID;
    private String nombre;
    private BigDecimal precio;

    public TarifaDTO(int tarifaID, String nombre, BigDecimal precio) {
        this.tarifaID = tarifaID;
        this.nombre = nombre;
        this.precio = precio;
    }
    // Getters y Setters...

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