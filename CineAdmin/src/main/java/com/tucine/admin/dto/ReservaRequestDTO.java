package com.tucine.admin.dto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class ReservaRequestDTO {
    private int usuarioID;
    private int funcionID;
    private BigDecimal totalPagado;
    private List<Integer> asientosIDs;
    private Map<Integer, Integer> golosinas;

    public ReservaRequestDTO() {
    }

    // Constructor completo para facilitar la creación desde el controlador
    public ReservaRequestDTO(int usuarioID, int funcionID, BigDecimal totalPagado, List<Integer> asientosIDs, Map<Integer, Integer> golosinas) {
        this.usuarioID = usuarioID;
        this.funcionID = funcionID;
        this.totalPagado = totalPagado;
        this.asientosIDs = asientosIDs;
        this.golosinas = golosinas;
    }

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

    public List<Integer> getAsientosIDs() {
        return asientosIDs;
    }

    public void setAsientosIDs(List<Integer> asientosIDs) {
        this.asientosIDs = asientosIDs;
    }

    public Map<Integer, Integer> getGolosinas() {
        return golosinas;
    }

    public void setGolosinas(Map<Integer, Integer> golosinas) {
        this.golosinas = golosinas;
    }
}