package com.tucine.kiosco.dto;

import java.math.BigDecimal;

public class GolosinaDTO {

    private int productoID;
    private String nombre;
    private BigDecimal precio;
    private String tipo;
    private String rutaImagen;
    private int stock; // Nuevo campo

    // Constructor para mapeo
    public GolosinaDTO(int productoID, String nombre, BigDecimal precio, String tipo, String rutaImagen, int stock) {
        this.productoID = productoID;
        this.nombre = nombre;
        this.precio = precio;
        this.tipo = tipo;
        this.rutaImagen = rutaImagen;
        this.stock = stock;
    }

    public GolosinaDTO() {
    }

    // Getters y Setters
    // (Genera todos con Alt + Insert)

    public int getProductoID() {
        return productoID;
    }

    public void setProductoID(int productoID) {
        this.productoID = productoID;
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getRutaImagen() {
        return rutaImagen;
    }

    public void setRutaImagen(String rutaImagen) {
        this.rutaImagen = rutaImagen;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}