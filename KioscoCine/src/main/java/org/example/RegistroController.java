package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import org.example.dto.RegistroRequestDTO;
import org.example.service.ApiClient;

import java.io.IOException;

public class RegistroController {

    // --- Campos del Formulario ---
    @FXML private TextField txtNombre;
    @FXML private TextField txtApellido;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtPassword;
    @FXML private PasswordField txtPasswordConfirm;
    @FXML private TextField txtDNI;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtCiudad;
    @FXML private DatePicker dateFechaNacimiento;
    @FXML private ComboBox<String> cmbSexo;

    // --- Controles de UI ---
    @FXML private Label lblError;
    @FXML private Button btnRegistrar;
    @FXML private Button btnVolver;

    // --- Controles para el Fondo Responsivo ---
    @FXML private StackPane stackFondo;
    @FXML private ImageView imgFondo;
    @FXML private Rectangle rectOverlay;

    @FXML
    private void initialize() {
        // 1. Llenar opciones de sexo
        cmbSexo.getItems().addAll("M", "F", "Otro");

        // 2. Ocultar mensaje de error inicial
        lblError.setVisible(false);

        // 3. Lógica de Fondo Responsivo (Binding)
        // Esto ajusta el tamaño de la imagen y el recuadro negro al tamaño de la ventana
        // Se hace aquí en Java para evitar errores de carga en el FXML
        if (stackFondo != null && imgFondo != null && rectOverlay != null) {
            imgFondo.fitWidthProperty().bind(stackFondo.widthProperty());
            imgFondo.fitHeightProperty().bind(stackFondo.heightProperty());

            rectOverlay.widthProperty().bind(stackFondo.widthProperty());
            rectOverlay.heightProperty().bind(stackFondo.heightProperty());
        }
    }

    @FXML
    private void handleRegistroButtonAction() {
        lblError.setVisible(false);

        // 1. Validar campos vacíos o contraseñas que no coinciden
        if (!validarCampos()) {
            return;
        }

        try {
            // 2. Crear el objeto de transferencia (DTO)
            RegistroRequestDTO request = new RegistroRequestDTO();
            request.setNombre(txtNombre.getText());
            request.setApellido(txtApellido.getText());
            request.setEmail(txtEmail.getText());
            request.setPassword(txtPassword.getText());
            request.setDni(txtDNI.getText());
            request.setTelefono(txtTelefono.getText());
            request.setFechaNacimiento(dateFechaNacimiento.getValue());
            request.setSexo(cmbSexo.getValue());
            request.setCiudad(txtCiudad.getText());

            // 3. Llamar al Servidor (API)
            // El servidor devuelve un String simple si todo sale bien
            String respuesta = ApiClient.getInstancia().post("/auth/registro", request, String.class);

            // 4. Mostrar éxito
            mostrarMensaje("¡Registro exitoso! " + respuesta, false);

            // Opcional: Limpiar campos o redirigir al login tras unos segundos
            // limpiarCampos();

        } catch (Exception e) {
            e.printStackTrace();
            // Si el servidor devuelve error (ej. email duplicado), lo mostramos aquí
            mostrarMensaje("Error: " + e.getMessage(), true);
        }
    }

    private boolean validarCampos() {
        if (txtNombre.getText().isEmpty() || txtApellido.getText().isEmpty() ||
                txtEmail.getText().isEmpty() || txtPassword.getText().isEmpty() ||
                txtDNI.getText().isEmpty() || dateFechaNacimiento.getValue() == null ||
                cmbSexo.getValue() == null) {

            mostrarMensaje("Por favor, complete todos los campos obligatorios.", true);
            return false;
        }

        if (!txtPassword.getText().equals(txtPasswordConfirm.getText())) {
            mostrarMensaje("Las contraseñas no coinciden.", true);
            return false;
        }

        if (txtPassword.getText().length() < 6) {
            mostrarMensaje("La contraseña debe tener al menos 6 caracteres.", true);
            return false;
        }

        return true;
    }

    @FXML
    private void handleVolverButtonAction() throws IOException {
        App.setRoot("login");
    }

    /**
     * Muestra un mensaje en el Label de error/éxito.
     * @param mensaje El texto a mostrar.
     * @param esError Si es true, sale rojo. Si es false, sale verde.
     */
    private void mostrarMensaje(String mensaje, boolean esError) {
        lblError.setText(mensaje);
        if (esError) {
            lblError.setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold;"); // Rojo
        } else {
            lblError.setStyle("-fx-text-fill: #2ecc71; -fx-font-weight: bold;"); // Verde
        }
        lblError.setVisible(true);
    }
}