package com.tucine.kiosco.repository;

import com.tucine.kiosco.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Integer> {
    @Procedure(name = "sp_CrearReserva", outputParameterName = "NuevaReservaID")
    Integer sp_CrearReserva(
            @Param("UsuarioID") int usuarioID,
            @Param("FuncionID") int funcionID,
            @Param("TotalPagado") BigDecimal totalPagado,
            @Param("ListaAsientosIDs") String listaAsientosIDs,
            @Param("ListaGolosinas") String listaGolosinas
    );
    // Spring genera el SQL automáticamente gracias al nombre del método
    List<Reserva> findByUsuario_UsuarioID(int usuarioID);
}

