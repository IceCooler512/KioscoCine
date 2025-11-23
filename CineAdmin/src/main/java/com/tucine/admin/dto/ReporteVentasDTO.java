package com.tucine.admin.dto;

import java.math.BigDecimal;

// Un DTO genérico para gráficos (Etiqueta, Valor)
public class ReporteVentasDTO {
    private String etiqueta; // Ej: "Oppenheimer"
    private BigDecimal valor; // Ej: 5000.00 (Total vendido)

    public ReporteVentasDTO() {
    }

    public ReporteVentasDTO(String etiqueta, BigDecimal valor) {
        this.etiqueta = etiqueta;
        this.valor = valor;
    }

    // Getters y Setters (Alt+Insert)

    public String getEtiqueta() {
        return etiqueta;
    }

    public void setEtiqueta(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public BigDecimal getValor() {
        return valor;
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }
}