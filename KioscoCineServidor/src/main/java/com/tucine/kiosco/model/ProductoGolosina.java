package com.tucine.kiosco.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "Productos_Golosinas") // Mapea a la tabla con el guion bajo
public class ProductoGolosina { // Pero la clase se llama así

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProductoID")
    private int productoID;

    @Column(name = "Nombre", nullable = false)
    private String nombre;

    // --- ESTA ES LA LÍNEA CORREGIDA ---
    @Column(name = "Precio")
    private BigDecimal precio;

    @Column(name = "Tipo")
    private String tipo;

    @Column(name = "RutaImagen")
    private String rutaImagen;

    @Column(name = "Stock")
    private int stock;

    // Constructor vacío
    public ProductoGolosina() {
    }

    // Getters y Setters
    // (Generados con Alt + Insert)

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