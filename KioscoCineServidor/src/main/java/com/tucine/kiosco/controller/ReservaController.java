package com.tucine.kiosco.controller;

import com.tucine.kiosco.dto.HistorialCompraDTO;
import com.tucine.kiosco.dto.ReservaRequestDTO;
import com.tucine.kiosco.dto.ReservaResponseDTO;
import com.tucine.kiosco.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.util.List;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    @GetMapping("/usuario/{id}/historial")
    public ResponseEntity<List<HistorialCompraDTO>> getHistorial(@PathVariable int id) {
        return ResponseEntity.ok(reservaService.getHistorialUsuario(id));
    }

    // Inyectar el nuevo servicio (no olvides el Autowired si no usas constructor)
    @Autowired
    private com.tucine.kiosco.service.PdfServiceImpl pdfService;

    @Autowired
    private ReservaService reservaService;

    /**
     * Endpoint para crear una nueva reserva.
     * Escucha en: POST /api/reservas
     *
     * @param request El cuerpo JSON de la solicitud de reserva.
     * @return El ID de la reserva creada o un mensaje de error.
     */


    @PostMapping
    public ResponseEntity<?> crearReserva(@RequestBody ReservaRequestDTO request) {
        try {
            ReservaResponseDTO response = reservaService.crearReserva(request);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            // Captura errores, especialmente el de "Asientos no disponibles"
            // Devolvemos un 400 Bad Request con el mensaje de error.
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}/ticket")
    public ResponseEntity<byte[]> descargarTicket(@PathVariable int id) {
        byte[] pdfBytes = pdfService.generarTicketPdf(id);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=ticket_" + id + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdfBytes);
    }

    /**
     * POST /api/reservas/{id}/validar
     */
    @PostMapping("/{id}/validar")
    public ResponseEntity<?> validarIngreso(@PathVariable int id) {
        try {
            String mensaje = reservaService.validarIngreso(id);
            return ResponseEntity.ok(mensaje); // 200 OK
        } catch (RuntimeException e) {
            // Devolvemos 409 Conflict o 400 Bad Request si ya fue usado
            return ResponseEntity.status(409).body(e.getMessage());
        }
    }

}