package org.example.dto;
import java.math.BigDecimal;

public class TarifaDTO {
    private int tarifaID;
    private String nombre;
    private BigDecimal precio;

    public TarifaDTO() {} // Constructor vacío obligatorio para Jackson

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

    // Para que el ComboBox muestre el nombre bonito
    @Override
    public String toString() {
        return nombre + " (S/ " + precio + ")";
    }
}