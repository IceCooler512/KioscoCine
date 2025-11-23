package com.tucine.kiosco.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.tucine.kiosco.model.DetalleReserva;
import com.tucine.kiosco.model.Reserva;
import com.tucine.kiosco.repository.ReservaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;

@Service
public class PdfServiceImpl {

    @Autowired
    private ReservaRepository reservaRepository;

    public byte[] generarTicketPdf(int reservaId) {
        Reserva reserva = reservaRepository.findById(reservaId)
                .orElseThrow(() -> new RuntimeException("Reserva no encontrada"));

        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Document document = new Document(PageSize.A6); // Tamaño ticket pequeño
            PdfWriter.getInstance(document, out);
            document.open();

            // Fuentes
            Font fontTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
            Font fontNormal = FontFactory.getFont(FontFactory.HELVETICA, 10);
            Font fontNegrita = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);

            // 1. Encabezado
            Paragraph titulo = new Paragraph("CINE KIOSCO", fontTitulo);
            titulo.setAlignment(Element.ALIGN_CENTER);
            document.add(titulo);

            document.add(new Paragraph("------------------------------------------------", fontNormal));

            // 2. Datos de la Película
            document.add(new Paragraph("Película: " + reserva.getFuncion().getPelicula().getTitulo(), fontNegrita));

            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            String fechaStr = reserva.getFuncion().getFechaHoraInicio().format(fmt);
            document.add(new Paragraph("Fecha/Hora: " + fechaStr, fontNormal));

            // Obtener nombre de sala (asumiendo que lo tienes cargado o lo buscas)
            // Por simplicidad, mostramos ID, pero idealmente deberías traer el nombre
            document.add(new Paragraph("Sala ID: " + reserva.getFuncion().getSalaID(), fontNormal));

            document.add(new Paragraph(" ", fontNormal)); // Espacio

            // 3. Tabla de Asientos
            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);
            table.addCell(new PdfPCell(new Phrase("Asiento", fontNegrita)));
            table.addCell(new PdfPCell(new Phrase("Precio", fontNegrita)));

            for (DetalleReserva det : reserva.getDetallesReserva()) {
                String asiento = det.getAsiento().getFila() + det.getAsiento().getNumero();
                table.addCell(new Phrase(asiento, fontNormal));
                table.addCell(new Phrase("S/ " + det.getPrecioPagado(), fontNormal));
            }
            document.add(table);

            document.add(new Paragraph(" ", fontNormal));

            // 4. Totales
            Paragraph total = new Paragraph("TOTAL PAGADO: S/ " + reserva.getTotalPagado(), fontNegrita);
            total.setAlignment(Element.ALIGN_RIGHT);
            document.add(total);

            document.add(new Paragraph("------------------------------------------------", fontNormal));

            // 5. Código de Reserva (Simulado como texto grande)
            Paragraph codigo = new Paragraph("COD: " + reserva.getReservaID(), fontTitulo);
            codigo.setAlignment(Element.ALIGN_CENTER);
            document.add(codigo);

            Paragraph cliente = new Paragraph("Cliente: " + reserva.getUsuario().getNombre(), fontNormal);
            cliente.setAlignment(Element.ALIGN_CENTER);
            document.add(cliente);

            document.close();
            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Error al generar PDF: " + e.getMessage());
        }
    }
}