package org.example.dto;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class ReservaRequestDTO {
    private int usuarioID;
    private int funcionID;
    private BigDecimal totalPagado;

    // --- CAMBIO AQUÍ ---
    // Antes: private List<Integer> asientosIDs;
    private Map<Integer, BigDecimal> asientosConPrecio; // ID del Asiento -> Precio

    private Map<Integer, Integer> golosinas;

    public ReservaRequestDTO() {}

    // Getters y Setters actualizados

    public int getUsuarioID() {
        return usuarioID;
    }

    public void setUsuarioID(int usuarioID) {
        this.usuarioID = usuarioID;
    }

    public int getFuncionID() {
        return funcionID;
    }

    public void setFuncionID(int funcionID) {
        this.funcionID = funcionID;
    }

    public BigDecimal getTotalPagado() {
        return totalPagado;
    }

    public void setTotalPagado(BigDecimal totalPagado) {
        this.totalPagado = totalPagado;
    }

    public Map<Integer, BigDecimal> getAsientosConPrecio() {
        return asientosConPrecio;
    }

    public void setAsientosConPrecio(Map<Integer, BigDecimal> asientosConPrecio) {
        this.asientosConPrecio = asientosConPrecio;
    }

    public Map<Integer, Integer> getGolosinas() {
        return golosinas;
    }

    public void setGolosinas(Map<Integer, Integer> golosinas) {
        this.golosinas = golosinas;
    }
}