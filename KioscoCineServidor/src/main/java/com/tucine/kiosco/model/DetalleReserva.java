package com.tucine.kiosco.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "Detalle_Reservas")
public class DetalleReserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "DetalleReservaID")
    private int detalleReservaID;

    // --- RELACIÓN #1: Muchos-a-Uno (La clave) ---
    // Muchos detalles (@Many) pertenecen a una reserva (@ToOne).
    @ManyToOne
    @JoinColumn(name = "ReservaID", nullable = false) // La Columna FK
    private Reserva reserva;

    // --- RELACIÓN #2: Muchos-a-Uno ---
    // Muchos detalles (@Many) pueden apuntar a un asiento (@ToOne).
    @ManyToOne
    @JoinColumn(name = "AsientoID", nullable = false) // La Columna FK
    private Asiento asiento;

    @Column(name = "PrecioPagado", nullable = false)
    private BigDecimal precioPagado;

    // Constructor vacío
    public DetalleReserva() {}

    // Getters y Setters
    // (Genera todos con Alt + Insert)

    public int getDetalleReservaID() {
        return detalleReservaID;
    }

    public void setDetalleReservaID(int detalleReservaID) {
        this.detalleReservaID = detalleReservaID;
    }

    public Reserva getReserva() {
        return reserva;
    }

    public void setReserva(Reserva reserva) {
        this.reserva = reserva;
    }

    public Asiento getAsiento() {
        return asiento;
    }

    public void setAsiento(Asiento asiento) {
        this.asiento = asiento;
    }

    public BigDecimal getPrecioPagado() {
        return precioPagado;
    }

    public void setPrecioPagado(BigDecimal precioPagado) {
        this.precioPagado = precioPagado;
    }
}