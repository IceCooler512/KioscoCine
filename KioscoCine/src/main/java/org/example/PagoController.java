package org.example;

import javafx.concurrent.Task;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.example.dto.ReservaRequestDTO;
import org.example.dto.ReservaResponseDTO;
import org.example.model.*;
import org.example.service.ApiClient;
import org.example.util.GestorSesion;

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class PagoController {

    // --- Controles FXML ---
    @FXML private Button btnVolver, btnConfirmarPago, btnVolverInicio;
    @FXML private Label lblResumenPelicula, lblResumenHorario, lblResumenAsientos, lblResumenGolosinas, lblTotalPagar, lblError, lblCodigoReserva;

    // --- CAMBIO 1: Actualizamos los contenedores ---
    // Antes era vboxContenido, ahora es hboxPrincipal (el contenedor split-screen)
    @FXML private HBox hboxPrincipal;
    @FXML private VBox vboxCargando, vboxExito;

    // Contenedores de Formulario
    @FXML private VBox formTarjeta, formQR;
    @FXML private ToggleButton btnMetodoTarjeta, btnMetodoQR;

    // Campos de texto
    @FXML private TextField txtNumTarjeta, txtFechaVenc;
    @FXML private PasswordField txtCVV;
    @FXML private ImageView imgQR;

    // --- Lógica ---
    private GestorSesion sesion;
    private double totalGeneral = 0;
    private NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("es", "PE"));

    @FXML
    private void initialize() {
        sesion = GestorSesion.getInstancia();
        lblError.setVisible(false);

        cargarResumenCompleto();

        try (InputStream is = getClass().getResourceAsStream("/img/qr_demo.png")) {
            if(is != null) imgQR.setImage(new Image(is));
        } catch (Exception e) {
            System.err.println("No se pudo cargar la imagen QR");
        }

        mostrarFormularioTarjeta();
    }

    @FXML
    private void mostrarFormularioTarjeta() {
        formTarjeta.setVisible(true);
        formQR.setVisible(false);
    }

    @FXML
    private void mostrarFormularioQR() {
        formTarjeta.setVisible(false);
        formQR.setVisible(true);
    }

    private void cargarResumenCompleto() {
        Pelicula p = sesion.getPeliculaSeleccionada();
        Funcion f = sesion.getFuncionSeleccionada();
        Map<Asiento, BigDecimal> mapaAsientos = sesion.getAsientosSeleccionados();
        Map<Productos_Golosinas, Integer> g = sesion.getCarritoGolosinas();

        if (p != null) lblResumenPelicula.setText(p.getTitulo());
        if (f != null) lblResumenHorario.setText(f.getNombreSala() + " - " + f.getFechaHoraInicio().format(DetallePeliculaController.HORA_FORMATTER));

        double totalBoletos = 0;
        if (mapaAsientos != null && !mapaAsientos.isEmpty()) {
            String asientosStr = mapaAsientos.keySet().stream()
                    .map(as -> as.getFila() + as.getNumero())
                    .collect(Collectors.joining(", "));
            lblResumenAsientos.setText(asientosStr);

            totalBoletos = mapaAsientos.values().stream()
                    .mapToDouble(BigDecimal::doubleValue)
                    .sum();
        } else {
            lblResumenAsientos.setText("Ninguno");
        }

        double totalGolosinas = 0;
        if (g != null && !g.isEmpty()) {
            totalGolosinas = g.entrySet().stream().mapToDouble(e -> e.getKey().getPrecio() * e.getValue()).sum();
            lblResumenGolosinas.setText(g.size() + " item(s) seleccionados");
        } else {
            lblResumenGolosinas.setText("Ninguna");
        }

        totalGeneral = totalBoletos + totalGolosinas;
        lblTotalPagar.setText(currencyFormatter.format(totalGeneral));
    }

    @FXML
    private void handleConfirmarPagoAction() {
        if (btnMetodoTarjeta.isSelected()) {
            if(txtNumTarjeta.getText().isEmpty() || txtFechaVenc.getText().isEmpty() || txtCVV.getText().isEmpty()) {
                mostrarError("Por favor, complete los datos de la tarjeta.");
                return;
            }
        }

        lblError.setVisible(false);

        // --- CAMBIO 2: Ocultamos el HBox Principal en lugar del VBox antiguo ---
        hboxPrincipal.setVisible(false);
        vboxCargando.setVisible(true);

        btnVolver.setDisable(true);
        btnConfirmarPago.setDisable(true);

        ReservaRequestDTO request = new ReservaRequestDTO();
        request.setUsuarioID(sesion.getUsuarioLogueado().getUsuarioID());
        request.setFuncionID(sesion.getFuncionSeleccionada().getFuncionID());
        request.setTotalPagado(BigDecimal.valueOf(totalGeneral));

        Map<Integer, BigDecimal> asientosConPrecio = new HashMap<>();
        if(sesion.getAsientosSeleccionados() != null) {
            for(Map.Entry<Asiento, BigDecimal> entry : sesion.getAsientosSeleccionados().entrySet()) {
                asientosConPrecio.put(entry.getKey().getAsientoID(), entry.getValue());
            }
        }
        request.setAsientosConPrecio(asientosConPrecio);

        Map<Integer, Integer> mapGolosinas = new HashMap<>();
        if(sesion.getCarritoGolosinas() != null) {
            for(Map.Entry<Productos_Golosinas, Integer> entry : sesion.getCarritoGolosinas().entrySet()) {
                mapGolosinas.put(entry.getKey().getProductoID(), entry.getValue());
            }
        }
        request.setGolosinas(mapGolosinas);

        Task<Integer> tarea = new Task<>() {
            @Override
            protected Integer call() throws Exception {
                Thread.sleep(2000);
                ReservaResponseDTO response = ApiClient.getInstancia().post("/reservas", request, ReservaResponseDTO.class);
                return response.getReservaIDGenerada();
            }
        };

        tarea.setOnSucceeded(e -> {
            mostrarExito(tarea.getValue());
        });

        tarea.setOnFailed(e -> {
            Throwable ex = tarea.getException();
            String msg = "Error desconocido.";
            if (ex.getMessage().contains("Asientos no disponibles")) {
                msg = "¡Lo sentimos! Alguien acaba de ganar esos asientos.";
            } else {
                msg = "Error del sistema: " + ex.getMessage();
            }
            mostrarError(msg);

            // --- CAMBIO 3: Restauramos la UI si falla ---
            vboxCargando.setVisible(false);
            hboxPrincipal.setVisible(true);

            btnVolver.setDisable(false);
            btnConfirmarPago.setDisable(false);
        });

        new Thread(tarea).start();
    }

    private void mostrarExito(int idReserva) {
        vboxCargando.setVisible(false);
        lblCodigoReserva.setText("#" + idReserva);
        vboxExito.setVisible(true);
        descargarYAbrirPDF(idReserva);
    }

    private void descargarYAbrirPDF(int idReserva) {
        Task<Void> task = new Task<>() {
            @Override
            protected Void call() throws Exception {
                byte[] pdfBytes = ApiClient.getInstancia().getBytes("/reservas/" + idReserva + "/ticket");
                File archivo = new File("ticket_cine_" + idReserva + ".pdf");
                try (FileOutputStream fos = new FileOutputStream(archivo)) {
                    fos.write(pdfBytes);
                }
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().open(archivo);
                }
                return null;
            }
        };
        new Thread(task).start();
    }

    private void mostrarError(String msg) {
        lblError.setText(msg);
        lblError.setVisible(true);
    }

    @FXML private void handleVolverAction() throws IOException { App.setRoot("golosinas"); }

    @FXML private void handleVolverInicioAction() throws IOException {
        sesion.cerrarSesion();
        App.setRoot("cartelera");
    }
}