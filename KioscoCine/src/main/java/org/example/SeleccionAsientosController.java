package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import org.example.dto.AsientoDTO;
import org.example.dto.TarifaDTO;
import org.example.model.Asiento;
import org.example.model.Funcion;
import org.example.model.Pelicula;
import org.example.service.ApiClient;
import org.example.util.GestorSesion;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.*;

public class SeleccionAsientosController {

    // --- FXML Principal ---
    @FXML private BorderPane panelPrincipal; // Para desactivarlo visualmente
    @FXML private GridPane gridPaneAsientos;
    @FXML private Label lblPeliculaTitulo, lblFuncionInfo, lblPrecioBoleto, lblTotal;
    @FXML private VBox vboxAsientosSeleccionados;
    @FXML private Button btnContinuar;

    // --- FXML Overlay (Modal) ---
    @FXML private StackPane overlayTarifa;
    @FXML private ComboBox<TarifaDTO> cmbTarifas;

    // --- Lógica ---
    private Funcion funcionActual;
    private Pelicula peliculaActual;
    private Map<Asiento, BigDecimal> seleccion = new HashMap<>();
    private List<TarifaDTO> tarifasDisponibles;
    private NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("es", "PE"));

    // Variables temporales para el flujo del modal
    private ToggleButton botonAsientoActual;
    private Asiento asientoActual;

    @FXML
    private void initialize() {
        funcionActual = GestorSesion.getInstancia().getFuncionSeleccionada();
        peliculaActual = GestorSesion.getInstancia().getPeliculaSeleccionada();

        if (funcionActual != null && peliculaActual != null) {
            lblPeliculaTitulo.setText(peliculaActual.getTitulo());
            lblFuncionInfo.setText(funcionActual.getNombreSala() + " - " +
                    funcionActual.getFechaHoraInicio().format(DetallePeliculaController.HORA_FORMATTER));

            cargarTarifas();
            dibujarMapaAsientos();
            actualizarResumen();
        }
    }

    private void cargarTarifas() {
        try {
            TarifaDTO[] dtos = ApiClient.getInstancia().get("/tarifas", TarifaDTO[].class);
            tarifasDisponibles = Arrays.asList(dtos);

            // Llenar el combo del modal
            cmbTarifas.getItems().addAll(tarifasDisponibles);
            if (!tarifasDisponibles.isEmpty()) {
                cmbTarifas.getSelectionModel().select(0);
                lblPrecioBoleto.setText("Desde: " + currencyFormatter.format(tarifasDisponibles.get(0).getPrecio()));
            }
        } catch (Exception e) {
            e.printStackTrace();
            lblPrecioBoleto.setText("Error cargando tarifas");
        }
    }

    private void dibujarMapaAsientos() {
        gridPaneAsientos.getChildren().clear();
        try {
            String url = "/funciones/" + funcionActual.getFuncionID() + "/asientos";
            AsientoDTO[] dtos = ApiClient.getInstancia().get(url, AsientoDTO[].class);

            int filaActualGrid = 0;
            char filaActualAsiento = ' ';

            for (AsientoDTO dto : dtos) {
                Asiento asiento = new Asiento();
                asiento.setAsientoID(dto.getAsientoID());
                asiento.setFila(dto.getFila());
                asiento.setNumero(dto.getNumero());
                asiento.setEstado(dto.getEstado());

                if (asiento.getFila().charAt(0) != filaActualAsiento) {
                    filaActualAsiento = asiento.getFila().charAt(0);
                    filaActualGrid++;
                    Label lblFila = new Label(asiento.getFila() + " ");
                    lblFila.setStyle("-fx-font-weight: bold; -fx-text-fill: white;");
                    gridPaneAsientos.add(lblFila, 0, filaActualGrid);
                }

                ToggleButton btnAsiento = new ToggleButton(String.valueOf(asiento.getNumero()));

                String estiloLibre = "-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-cursor: hand;";
                String estiloOcupado = "-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-opacity: 0.5;";
                String estiloSeleccionado = "-fx-background-color: #3498db; -fx-text-fill: white;";

                if ("Ocupado".equals(asiento.getEstado())) {
                    btnAsiento.setDisable(true);
                    btnAsiento.setStyle(estiloOcupado);
                } else {
                    btnAsiento.setStyle(estiloLibre);
                }

                // --- LÓGICA DE CLIC ---
                btnAsiento.setOnAction(event -> {
                    if (btnAsiento.isSelected()) {
                        // ABRIENDO EL MODAL
                        botonAsientoActual = btnAsiento;
                        asientoActual = asiento;

                        // Reiniciar combo al primero
                        if(!cmbTarifas.getItems().isEmpty()) cmbTarifas.getSelectionModel().selectFirst();

                        // Mostrar overlay y desactivar fondo
                        overlayTarifa.setVisible(true);
                        panelPrincipal.setDisable(true); // Bloquea clics atrás

                    } else {
                        // Deseleccionar (Click para quitar)
                        seleccion.remove(asiento);
                        btnAsiento.setStyle(estiloLibre);
                        actualizarResumen();
                    }
                });

                gridPaneAsientos.add(btnAsiento, asiento.getNumero(), filaActualGrid);
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

    // --- MÉTODOS DEL MODAL ---

    @FXML
    private void confirmarSeleccionAsiento() {
        TarifaDTO tarifa = cmbTarifas.getValue();
        if (tarifa != null && asientoActual != null) {
            // Guardar selección
            seleccion.put(asientoActual, tarifa.getPrecio());

            // Cambiar estilo visual
            botonAsientoActual.setStyle("-fx-background-color: #3498db; -fx-text-fill: white;"); // Azul

            cerrarModal();
            actualizarResumen();
        }
    }

    @FXML
    private void cancelarSeleccionAsiento() {
        // Si cancela, desmarcamos el botón visualmente
        if (botonAsientoActual != null) {
            botonAsientoActual.setSelected(false);
        }
        cerrarModal();
    }

    private void cerrarModal() {
        overlayTarifa.setVisible(false);
        panelPrincipal.setDisable(false); // Reactivar fondo
        botonAsientoActual = null;
        asientoActual = null;
    }

    // ---------------------------

    private void actualizarResumen() {
        vboxAsientosSeleccionados.getChildren().clear();
        double total = 0;

        if (seleccion.isEmpty()) {
            vboxAsientosSeleccionados.getChildren().add(new Label("Ninguno seleccionado."));
        } else {
            for (Map.Entry<Asiento, BigDecimal> entry : seleccion.entrySet()) {
                Asiento a = entry.getKey();
                BigDecimal precio = entry.getValue();
                total += precio.doubleValue();

                Label lbl = new Label(a.getFila() + a.getNumero() + " (" + currencyFormatter.format(precio) + ")");
                lbl.setStyle("-fx-text-fill: #ecf0f1;");
                vboxAsientosSeleccionados.getChildren().add(lbl);
            }
        }
        lblTotal.setText(currencyFormatter.format(total));
        btnContinuar.setDisable(seleccion.isEmpty());
    }

    @FXML private void handleContinuarAction() throws IOException {
        GestorSesion.getInstancia().setAsientosSeleccionados(seleccion);
        App.setRoot("golosinas");
    }

    @FXML private void handleVolverAction() throws IOException { App.setRoot("detallePelicula"); }
}