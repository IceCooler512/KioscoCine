package com.tucine.admin;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import java.io.IOException;

public class DashboardController {

    @FXML private BorderPane mainBorderPane;

    @FXML
    private void initialize() {
        mostrarReportes();
    }

    @FXML
    private void mostrarReportes() {
        cargarVista("vistaReportes.fxml");
    }

    @FXML
    private void mostrarPeliculas() {
        cargarVista("vistaPeliculas.fxml");
    }

    @FXML
    private void mostrarGolosinas() {
        cargarVista("listaGolosinas.fxml");
    }

    private void cargarVista(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            // Asumimos que la vista raíz es un VBox (según nuestros FXMLs)
            VBox vista = loader.load();
            // Ponemos esa vista en el centro del BorderPane principal
            mainBorderPane.setCenter(vista);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error cargando vista: " + fxmlFile);
        }
    }

    @FXML
    private void mostrarPorteria() {
        cargarVista("porteria.fxml");
    }
}