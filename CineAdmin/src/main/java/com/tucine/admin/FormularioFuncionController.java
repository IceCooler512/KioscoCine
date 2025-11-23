package com.tucine.admin;

import com.tucine.admin.dto.*;
import com.tucine.admin.service.ApiClient;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class FormularioFuncionController {

    @FXML private ComboBox<PeliculaDTO> cmbPelicula;
    @FXML private ComboBox<SalaDTO> cmbSala;
    @FXML private DatePicker dpFecha;
    @FXML private TextField txtHora;

    @FXML
    private void initialize() {
        cargarDatos();
    }

    private void cargarDatos() {
        try {
            // 1. Cargar Películas
            // Nota: Idealmente deberías tener un endpoint que traiga TODAS las películas, no solo cartelera
            PeliculaDTO[] cartelera = ApiClient.getInstancia().get("/peliculas?estado=Cartelera", PeliculaDTO[].class);
            PeliculaDTO[] estrenos = ApiClient.getInstancia().get("/peliculas?estado=Proximamente", PeliculaDTO[].class); // O "Estreno"
            cmbPelicula.getItems().addAll(cartelera);
            cmbPelicula.getItems().addAll(estrenos);

            cmbPelicula.setConverter(new StringConverter<>() {
                @Override public String toString(PeliculaDTO p) { return p != null ? p.getTitulo() : ""; }
                @Override public PeliculaDTO fromString(String s) { return null; }
            });

            // 2. Cargar Salas
            SalaDTO[] salas = ApiClient.getInstancia().get("/salas", SalaDTO[].class);
            cmbSala.getItems().addAll(salas);

            cmbSala.setConverter(new StringConverter<>() {
                @Override public String toString(SalaDTO s) { return s != null ? s.getNombre() : ""; }
                @Override public SalaDTO fromString(String s) { return null; }
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleGuardar() {
        try {
            // --- 1. VALIDACIÓN ---
            if (cmbPelicula.getValue() == null || cmbSala.getValue() == null ||
                    dpFecha.getValue() == null || txtHora.getText().isEmpty()) {

                System.err.println("Error: Todos los campos son obligatorios.");
                return;
            }

            // --- 2. PROCESAMIENTO DE FECHA Y HORA (Lo que te faltaba) ---
            LocalDate fecha = dpFecha.getValue();

            // Parsear la hora (formato HH:mm)
            LocalTime hora = LocalTime.parse(txtHora.getText().trim());

            // Combinar fecha y hora
            LocalDateTime fechaHora = LocalDateTime.of(fecha, hora);

            // --- VALIDACIÓN NUEVA ---
            if (fechaHora.isBefore(LocalDateTime.now())) {
                System.err.println("Error: No puedes programar funciones en el pasado.");
                // (Idealmente muestra un Alert aquí)
                return;
            }
            // ------------------------

            // --- 3. CREAR EL DTO ---
            FuncionRequestDTO request = new FuncionRequestDTO();
            request.setPeliculaID(cmbPelicula.getValue().getPeliculaID());
            request.setSalaID(cmbSala.getValue().getSalaID());
            request.setFechaHoraInicio(fechaHora);

            // --- 4. ENVIAR AL SERVIDOR ---
            ApiClient.getInstancia().post("/funciones", request, FuncionDTO.class);
            System.out.println("Función creada exitosamente.");

            // --- 5. CERRAR LA VENTANA ---
            ((Stage) txtHora.getScene().getWindow()).close();

        } catch (DateTimeParseException dtpe) {
            System.err.println("Error: La hora debe tener el formato HH:mm (ej: 18:30)");
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error al guardar: " + e.getMessage());
        }
    }
}