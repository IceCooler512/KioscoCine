package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import org.example.dto.LoginRequestDTO;
import org.example.dto.LoginResponseDTO;
import org.example.model.Usuario;
import org.example.service.ApiClient;
import org.example.util.GestorSesion;

import java.io.IOException;

public class LoginController {

    @FXML private TextField txtEmail;
    @FXML private PasswordField txtPassword;
    @FXML private Button btnLogin;
    @FXML private Button btnCrearCuenta;
    @FXML private Label lblError;

    // --- NUEVAS VARIABLES PARA EL DISEÑO ---
    @FXML private StackPane stackFondo;
    @FXML private ImageView imgFondo;
    @FXML private Rectangle rectOverlay;

    @FXML
    private void initialize() {
        lblError.setVisible(false);

        // --- LÓGICA RESPONSIVA (BINDING) ---
        // Esto hace que la imagen y el rectángulo negro siempre
        // tengan el mismo ancho y alto que el contenedor padre (stackFondo)
        if (stackFondo != null && imgFondo != null) {
            imgFondo.fitWidthProperty().bind(stackFondo.widthProperty());
            imgFondo.fitHeightProperty().bind(stackFondo.heightProperty());

            rectOverlay.widthProperty().bind(stackFondo.widthProperty());
            rectOverlay.heightProperty().bind(stackFondo.heightProperty());
        }
    }

    @FXML
    private void handleLoginButtonAction() {
        // ... (Tu código de login existente, no cambia) ...
        String email = txtEmail.getText();
        String password = txtPassword.getText();

        if (email.isEmpty() || password.isEmpty()) {
            mostrarError("Email y contraseña son obligatorios.");
            return;
        }

        try {
            LoginRequestDTO request = new LoginRequestDTO(email, password);
            LoginResponseDTO response = ApiClient.getInstancia().post("/auth/login", request, LoginResponseDTO.class);

            Usuario usuarioLogueado = new Usuario();
            usuarioLogueado.setUsuarioID(response.getUsuarioID());
            usuarioLogueado.setNombre(response.getNombre());
            usuarioLogueado.setEmail(response.getEmail());
            usuarioLogueado.setNivelUsuario(response.getNivelUsuario());

            GestorSesion.getInstancia().setUsuarioLogueado(usuarioLogueado);
            System.out.println("Login exitoso.");

            App.setRoot("cartelera");

        } catch (Exception e) {
            e.printStackTrace();
            mostrarError("Error: " + e.getMessage());
        }
    }

    @FXML
    private void handleCrearCuentaButtonAction() throws IOException {
        App.setRoot("registro");
    }

    @FXML
    private void handleSalir() {
        System.exit(0);
    }

    private void mostrarError(String mensaje) {
        lblError.setText(mensaje);
        lblError.setVisible(true);
    }
}