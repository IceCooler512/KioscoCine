package com.tucine.kiosco.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "Reservas")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ReservaID")
    private int reservaID;

    // --- RELACIÓN #1: Muchos-a-Uno ---
    // Muchas reservas (@Many) pueden pertenecer a un usuario (@ToOne).
    @ManyToOne
    @JoinColumn(name = "UsuarioID", nullable = false) // Columna FK en esta tabla
    private Usuario usuario;

    // --- RELACIÓN #2: Muchos-a-Uno ---
    // Muchas reservas (@Many) pueden ser para una función (@ToOne).
    @ManyToOne
    @JoinColumn(name = "FuncionID", nullable = false) // Columna FK en esta tabla
    private Funcion funcion;

    @Column(name = "FechaCreacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "Estado", nullable = false)
    private String estado;

    @Column(name = "TotalPagado", nullable = false)
    private BigDecimal totalPagado;

    // --- RELACIÓN #3: Uno-a-Muchos ---
    // Una reserva (@One) puede tener muchos detalles (@ToMany).
    // "mappedBy = 'reserva'" le dice a JPA: "La clave foránea está
    // en la variable 'reserva' de la clase DetalleReserva".
    @OneToMany(mappedBy = "reserva")
    private List<DetalleReserva> detallesReserva;

    @Column(name = "IngresoValidado")
    private boolean ingresoValidado;

    @Column(name = "FechaIngreso")
    private LocalDateTime fechaIngreso;

    // (Omitimos DetalleVentaGolosinas por ahora para simplificar)

    // Constructor vacío
    public Reserva() {}

    // Getters y Setters
    // (Genera todos con Alt + Insert)

    public int getReservaID() {
        return reservaID;
    }

    public void setReservaID(int reservaID) {
        this.reservaID = reservaID;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Funcion getFuncion() {
        return funcion;
    }

    public void setFuncion(Funcion funcion) {
        this.funcion = funcion;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public BigDecimal getTotalPagado() {
        return totalPagado;
    }

    public void setTotalPagado(BigDecimal totalPagado) {
        this.totalPagado = totalPagado;
    }

    public List<DetalleReserva> getDetallesReserva() {
        return detallesReserva;
    }

    public void setDetallesReserva(List<DetalleReserva> detallesReserva) {
        this.detallesReserva = detallesReserva;
    }

    public boolean isIngresoValidado() {
        return ingresoValidado;
    }

    public void setIngresoValidado(boolean ingresoValidado) {
        this.ingresoValidado = ingresoValidado;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDateTime fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
}