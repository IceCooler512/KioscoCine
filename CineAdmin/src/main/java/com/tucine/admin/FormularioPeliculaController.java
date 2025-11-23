package com.tucine.admin;

import com.tucine.admin.dto.PeliculaDTO;
import com.tucine.admin.service.ApiClient;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class FormularioPeliculaController {

    @FXML private TextField txtTitulo, txtDuracion, txtPoster;
    @FXML private TextArea txtSinopsis;
    @FXML private ComboBox<String> cmbClasificacion, cmbEstado;

    private PeliculaDTO peliculaEnEdicion; // Si es null, es nuevo. Si tiene datos, es edición.

    @FXML
    private void initialize() {
        cmbClasificacion.getItems().addAll("AP", "14+", "18+");
        cmbEstado.getItems().addAll("Cartelera", "Estreno", "Proximamente");
        cmbClasificacion.getSelectionModel().selectFirst();
        cmbEstado.getSelectionModel().selectFirst();
    }

    // --- MÉTODO NUEVO PARA LLENAR DATOS AL EDITAR ---
    public void setPelicula(PeliculaDTO pelicula) {
        this.peliculaEnEdicion = pelicula;

        // Llenar los campos
        txtTitulo.setText(pelicula.getTitulo());
        txtSinopsis.setText(pelicula.getSinopsis());
        cmbClasificacion.setValue(pelicula.getClasificacion());
        txtDuracion.setText(String.valueOf(pelicula.getDuracionMinutos()));
        cmbEstado.setValue(pelicula.getEstado());
        txtPoster.setText(pelicula.getRutaPoster());
    }

    @FXML
    private void handleGuardar() {
        try {
            PeliculaDTO dto = new PeliculaDTO();
            dto.setTitulo(txtTitulo.getText());
            dto.setSinopsis(txtSinopsis.getText());
            dto.setClasificacion(cmbClasificacion.getValue());
            dto.setDuracionMinutos(Integer.parseInt(txtDuracion.getText()));
            dto.setEstado(cmbEstado.getValue());
            dto.setRutaPoster(txtPoster.getText());

            if (peliculaEnEdicion == null) {
                // --- MODO CREAR (POST) ---
                ApiClient.getInstancia().post("/peliculas", dto, PeliculaDTO.class);
                System.out.println("Creado con éxito");
            } else {
                // --- MODO EDITAR (PUT) ---
                // Usamos el ID de la película que estamos editando
                ApiClient.getInstancia().put("/peliculas/" + peliculaEnEdicion.getPeliculaID(), dto, PeliculaDTO.class);
                System.out.println("Actualizado con éxito");
            }

            ((Stage) txtTitulo.getScene().getWindow()).close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleCancelar() {
        ((Stage) txtTitulo.getScene().getWindow()).close();
    }
}