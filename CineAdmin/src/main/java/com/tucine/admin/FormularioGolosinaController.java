package com.tucine.admin;

import com.tucine.admin.dto.GolosinaDTO;
import com.tucine.admin.service.ApiClient;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.math.BigDecimal;

public class FormularioGolosinaController {

    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtImagen;
    @FXML private ComboBox<String> cmbTipo;

    @FXML
    private void initialize() {
        // Llenar el combo de tipos
        cmbTipo.getItems().addAll("Snack", "Bebida", "Combo");
        cmbTipo.getSelectionModel().selectFirst();
    }

    @FXML
    private void handleGuardar() {
        try {
            // 1. Recoger datos
            String nombre = txtNombre.getText();
            String precioStr = txtPrecio.getText();
            String tipo = cmbTipo.getValue();
            String imagen = txtImagen.getText();

            // Validación simple
            if (nombre.isEmpty() || precioStr.isEmpty()) {
                System.out.println("Campos vacíos");
                return;
            }

            // 2. Crear DTO
            GolosinaDTO dto = new GolosinaDTO();
            dto.setNombre(nombre);
            dto.setPrecio(new BigDecimal(precioStr)); // Convertir texto a número
            dto.setTipo(tipo);
            dto.setRutaImagen(imagen);

            // 3. Enviar al Servidor
            ApiClient.getInstancia().post("/golosinas", dto, GolosinaDTO.class);

            // 4. Cerrar ventana
            ((Stage) txtNombre.getScene().getWindow()).close();
            System.out.println("Golosina guardada.");

        } catch (NumberFormatException e) {
            System.err.println("El precio debe ser un número válido (ej: 15.50)");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}