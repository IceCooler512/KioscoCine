package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.HistorialCompraDTO;
import com.tucine.kiosco.dto.ReservaRequestDTO;
import com.tucine.kiosco.dto.ReservaResponseDTO;
import com.tucine.kiosco.model.Reserva;
import com.tucine.kiosco.repository.PeliculaRepository;
import com.tucine.kiosco.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservaServiceImpl implements ReservaService {

    @Autowired
    private ReservaRepository reservaRepository;

    @Autowired
    private PeliculaRepository peliculaRepository; // Añade esta inyección arriba

    @Override
    public List<HistorialCompraDTO> getHistorialUsuario(int usuarioID) {
        List<Reserva> reservas = reservaRepository.findByUsuario_UsuarioID(usuarioID);

        return reservas.stream().map(r -> {
            // Obtenemos el título de la película (buscando por ID)
            String titulo = peliculaRepository.findById(r.getFuncion().getPeliculaID())
                    .map(p -> p.getTitulo())
                    .orElse("Desconocido");

            // Contamos los boletos (detalles)
            int cantidad = r.getDetallesReserva().size();

            return new HistorialCompraDTO(
                    r.getReservaID(),
                    titulo,
                    r.getFuncion().getFechaHoraInicio(),
                    cantidad,
                    r.getTotalPagado()
            );
        }).collect(Collectors.toList());
    }

    @Override
    @Transactional // Le dice a Spring que este método debe ser transaccional
    public ReservaResponseDTO crearReserva(ReservaRequestDTO request) {

        // 1. Convertir las listas/mapas de Java a los Strings
        //    planos que espera el Stored Procedure.

        // --- CAMBIO AQUÍ ---
        // Convertimos el Map<Integer, BigDecimal> al formato "ID:Precio,ID:Precio"
        String listaAsientosIDs = request.getAsientosConPrecio().entrySet().stream()
                .map(entry -> entry.getKey() + ":" + entry.getValue())
                .collect(Collectors.joining(","));
        // -------------------

        String listaGolosinas = request.getGolosinas().entrySet().stream()
                .map(entry -> entry.getKey() + ":" + entry.getValue())
                .collect(Collectors.joining(","));

        // 2. ¡Llamar al Repositorio, que llama al Stored Procedure!
        // Spring Data JPA manejará la llamada y la captura de errores.
        Integer idReservaGenerada;
        try {
            idReservaGenerada = reservaRepository.sp_CrearReserva(
                    request.getUsuarioID(),
                    request.getFuncionID(),
                    request.getTotalPagado(),
                    listaAsientosIDs,
                    listaGolosinas
            );
        } catch (Exception e) {
            // Si el SP lanza el RAISERROR (asientos ocupados),
            // JPA lo lanzará como una excepción de JDBC.
            throw new RuntimeException("Error al procesar la reserva: " + e.getMessage());
        }

        if (idReservaGenerada == null || idReservaGenerada <= 0) {
            throw new RuntimeException("El Stored Procedure no devolvió un ID de reserva válido.");
        }

        // 3. Devolver la respuesta
        return new ReservaResponseDTO(idReservaGenerada, "Reserva creada exitosamente.");
    }

    @Override
    public String validarIngreso(int reservaID) {
        Reserva reserva = reservaRepository.findById(reservaID)
                .orElseThrow(() -> new RuntimeException("Ticket no encontrado."));

        // 1. Verificar si ya entró
        if (reserva.isIngresoValidado()) {
            throw new RuntimeException("¡ALTO! Este ticket YA FUE USADO a las " + reserva.getFechaIngreso());
        }

        // 2. Verificar la fecha de la función (Opcional: solo dejar entrar si es hoy)
        // (Para facilitar tus pruebas, puedes comentar esto, pero en la vida real es vital)
        // LocalDate fechaFuncion = reserva.getFuncion().getFechaHoraInicio().toLocalDate();
        // if (!fechaFuncion.equals(LocalDate.now())) {
        //    throw new RuntimeException("Este ticket es para la función del " + fechaFuncion + ". No puede entrar hoy.");
        // }

        // 3. Marcar como ingresado
        reserva.setIngresoValidado(true);
        reserva.setFechaIngreso(LocalDateTime.now());
        reservaRepository.save(reserva);

        return "Acceso Autorizado. Función: " + reserva.getFuncion().getPelicula().getTitulo();
    }
}