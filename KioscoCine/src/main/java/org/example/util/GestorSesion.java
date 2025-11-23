package org.example.util;

import org.example.model.Asiento; // <-- NUEVO IMPORT
import org.example.model.Funcion;
import org.example.model.Pelicula;
import org.example.model.Productos_Golosinas; // <-- NUEVO IMPORT
import org.example.model.Usuario;

import java.math.BigDecimal;
import java.util.List; // <-- NUEVO IMPORT
import java.util.Map; // <-- NUEVO IMPORT

public class GestorSesion {

    private static GestorSesion instancia;

    private Usuario usuarioLogueado;
    private Pelicula peliculaSeleccionada;
    private Funcion funcionSeleccionada;

    // --- ¡NUEVOS ATRIBUTOS! ---
    private Map<Asiento, BigDecimal> asientosSeleccionados; // Asiento -> Precio escogido
    private Map<Productos_Golosinas, Integer> carritoGolosinas; // (Producto -> Cantidad)

    // Constructor privado
    private GestorSesion() {}

    // Método para obtener la única instancia
    public static GestorSesion getInstancia() {
        if (instancia == null) {
            instancia = new GestorSesion();
        }
        return instancia;
    }

    // --- Getters y Setters existentes ---
    public Usuario getUsuarioLogueado() { return usuarioLogueado; }
    public void setUsuarioLogueado(Usuario usuarioLogueado) { this.usuarioLogueado = usuarioLogueado; }

    public Pelicula getPeliculaSeleccionada() { return peliculaSeleccionada; }
    public void setPeliculaSeleccionada(Pelicula peliculaSeleccionada) { this.peliculaSeleccionada = peliculaSeleccionada; }

    public Funcion getFuncionSeleccionada() { return funcionSeleccionada; }
    public void setFuncionSeleccionada(Funcion funcionSeleccionada) { this.funcionSeleccionada = funcionSeleccionada; }

    // --- ¡NUEVOS Getters y Setters! ---
    public Map<Asiento, BigDecimal> getAsientosSeleccionados() { return asientosSeleccionados; }
    public void setAsientosSeleccionados(Map<Asiento, BigDecimal> asientosSeleccionados) { this.asientosSeleccionados = asientosSeleccionados; }

    public Map<Productos_Golosinas, Integer> getCarritoGolosinas() { return carritoGolosinas; }
    public void setCarritoGolosinas(Map<Productos_Golosinas, Integer> carritoGolosinas) { this.carritoGolosinas = carritoGolosinas; }

    // --- ¡MÉTODO ACTUALIZADO! ---
    public void cerrarSesion() {
        this.usuarioLogueado = null;
        this.peliculaSeleccionada = null;
        this.funcionSeleccionada = null;
        this.asientosSeleccionados = null;
        this.carritoGolosinas = null;
    }
}