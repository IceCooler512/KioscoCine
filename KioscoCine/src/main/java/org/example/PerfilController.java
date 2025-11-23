package org.example;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import org.example.dto.HistorialCompraDTO;
import org.example.model.Usuario;
import org.example.service.ApiClient;
import org.example.util.GestorSesion;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Locale;

public class PerfilController {

    // --- Controles Generales ---
    @FXML private Button btnVolver;
    @FXML private Label lblNombreLateral, lblNivelLateral;

    // --- Vistas (Paneles del StackPane) ---
    @FXML private VBox vistaDatos;
    @FXML private VBox vistaHistorial;
    @FXML private VBox vistaBeneficios;

    // --- Controles Vista Datos ---
    @FXML private Label lblMensajeDatos;
    @FXML private TextField txtEmail, txtDNI, txtNombre, txtApellido, txtTelefono, txtCiudad;
    @FXML private DatePicker dateFechaNacimiento;
    @FXML private ComboBox<String> cmbSexo;
    @FXML private Button btnGuardarCambios;

    // --- Controles Vista Historial ---
    @FXML private TableView<HistorialCompraDTO> tblHistorial;
    @FXML private TableColumn<HistorialCompraDTO, Integer> colID;
    @FXML private TableColumn<HistorialCompraDTO, String> colPelicula;
    @FXML private TableColumn<HistorialCompraDTO, LocalDateTime> colFecha;
    @FXML private TableColumn<HistorialCompraDTO, Integer> colBoletos;
    @FXML private TableColumn<HistorialCompraDTO, BigDecimal> colTotal;

    // --- Controles Vista Beneficios ---
    @FXML private Label lblNivelUsuario, lblPuntosUsuario;
    @FXML private Button btnHacerseSocio;

    private Usuario usuarioLogueado;
    private NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("es", "PE"));

    @FXML
    private void initialize() {
        Usuario uSesion = GestorSesion.getInstancia().getUsuarioLogueado();
        if (uSesion == null) return;

        try {
            // Cargar datos frescos
            String url = "/auth/usuario/" + uSesion.getUsuarioID();
            this.usuarioLogueado = ApiClient.getInstancia().get(url, Usuario.class);
            GestorSesion.getInstancia().setUsuarioLogueado(this.usuarioLogueado);

            // Llenar datos visuales laterales
            lblNombreLateral.setText(usuarioLogueado.getNombre());
            lblNivelLateral.setText("Nivel: " + usuarioLogueado.getNivelUsuario());

            // Configurar las sub-vistas
            configurarPestañaDatos();
            configurarPestañaHistorial();
            configurarPestañaBeneficios();

            // Mostrar datos por defecto
            mostrarVistaDatos();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // --- MÉTODOS DE NAVEGACIÓN ---
    @FXML
    private void mostrarVistaDatos() {
        vistaDatos.setVisible(true);
        vistaHistorial.setVisible(false);
        vistaBeneficios.setVisible(false);
    }

    @FXML
    private void mostrarVistaHistorial() {
        vistaDatos.setVisible(false);
        vistaHistorial.setVisible(true);
        vistaBeneficios.setVisible(false);
    }

    @FXML
    private void mostrarVistaBeneficios() {
        vistaDatos.setVisible(false);
        vistaHistorial.setVisible(false);
        vistaBeneficios.setVisible(true);
    }
    // -----------------------------

    private void configurarPestañaDatos() {
        if (cmbSexo.getItems().isEmpty()) cmbSexo.getItems().addAll("M", "F", "Otro");

        if (usuarioLogueado != null) {
            txtEmail.setText(usuarioLogueado.getEmail());
            txtDNI.setText(usuarioLogueado.getDNI()); // Ajustar getDni o getDNI según tu modelo
            txtNombre.setText(usuarioLogueado.getNombre());
            txtApellido.setText(usuarioLogueado.getApellido());
            txtTelefono.setText(usuarioLogueado.getTelefono());
            txtCiudad.setText(usuarioLogueado.getCiudad());
            if (usuarioLogueado.getFechaNacimiento() != null) dateFechaNacimiento.setValue(usuarioLogueado.getFechaNacimiento());
            if (usuarioLogueado.getSexo() != null) cmbSexo.setValue(usuarioLogueado.getSexo());
        }
    }

    private void configurarPestañaHistorial() {
        colID.setCellValueFactory(new PropertyValueFactory<>("reservaID"));
        colPelicula.setCellValueFactory(new PropertyValueFactory<>("tituloPelicula"));
        colBoletos.setCellValueFactory(new PropertyValueFactory<>("cantidadBoletos"));

        // Formato Moneda
        colTotal.setCellValueFactory(new PropertyValueFactory<>("totalPagado"));
        colTotal.setCellFactory(col -> new TableCell<>() {
            @Override protected void updateItem(BigDecimal item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : currencyFormatter.format(item));
            }
        });

        // Formato Fecha
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fechaHoraFuncion"));
        colFecha.setCellFactory(column -> new TableCell<>() {
            @Override protected void updateItem(LocalDateTime item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : formatter.format(item));
            }
        });

        try {
            String url = "/reservas/usuario/" + usuarioLogueado.getUsuarioID() + "/historial";
            HistorialCompraDTO[] historial = ApiClient.getInstancia().get(url, HistorialCompraDTO[].class);
            tblHistorial.setItems(FXCollections.observableArrayList(Arrays.asList(historial)));
        } catch (Exception e) { e.printStackTrace(); }
    }

    private void configurarPestañaBeneficios() {
        lblNivelUsuario.setText(usuarioLogueado.getNivelUsuario());
        lblPuntosUsuario.setText(String.valueOf(usuarioLogueado.getPuntosLealtad()));

        if ("Socio".equalsIgnoreCase(usuarioLogueado.getNivelUsuario())) {
            btnHacerseSocio.setText("¡YA ERES SOCIO!");
            btnHacerseSocio.setDisable(true);
        }
    }

    @FXML
    private void handleHacerseSocio() {
        try {
            ApiClient.getInstancia().post("/auth/usuario/" + usuarioLogueado.getUsuarioID() + "/ascender", null, String.class);
            lblNivelUsuario.setText("Socio");
            lblNivelLateral.setText("Nivel: Socio");
            btnHacerseSocio.setDisable(true);
            btnHacerseSocio.setText("¡YA ERES SOCIO!");
            usuarioLogueado.setNivelUsuario("Socio");
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    private void handleGuardarCambiosAction() {
        // (Aquí iría la lógica de actualización PUT si la implementamos)
        lblMensajeDatos.setText("Datos guardados localmente (Demo)");
        lblMensajeDatos.setVisible(true);
    }

    @FXML private void handleVolverAction() throws IOException { App.setRoot("cartelera"); }
}