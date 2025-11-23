package org.example;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import org.example.dto.FuncionDTO; // DTO
import org.example.model.Funcion;
import org.example.model.Pelicula;
import org.example.service.ApiClient; // API
import org.example.util.GestorSesion;

import java.io.IOException;
import java.io.InputStream;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DetallePeliculaController {

    @FXML private ImageView imgPoster;
    @FXML private Label lblTitulo, lblDuracion, lblClasificacion, lblSinopsis;
    @FXML private FlowPane flowHorarios;

    private Pelicula peliculaActual;

    public static final DateTimeFormatter HORA_FORMATTER = DateTimeFormatter.ofPattern("h:mm a", new Locale("es", "ES"));
    private static final DateTimeFormatter FECHA_FORMATTER = DateTimeFormatter.ofPattern("EEEE d 'de' MMMM", new Locale("es", "ES"));

    @FXML
    private void initialize() {
        peliculaActual = GestorSesion.getInstancia().getPeliculaSeleccionada();
        if (peliculaActual != null) {
            cargarDatosPelicula();
            cargarFunciones();
        }
    }

    private void cargarDatosPelicula() {
        lblTitulo.setText(peliculaActual.getTitulo());
        lblDuracion.setText(peliculaActual.getDuracionMinutos() + " min");
        lblClasificacion.setText(peliculaActual.getClasificacion());
        lblSinopsis.setText(peliculaActual.getSinopsis());
        try (InputStream is = getClass().getResourceAsStream("/img/posters/" + peliculaActual.getRutaPoster())) {
            imgPoster.setImage(is != null ? new Image(is) : new Image(getClass().getResourceAsStream("/org/example/img/default_poster.png")));
        } catch (Exception e) {}
    }

    private void cargarFunciones() {
        flowHorarios.getChildren().clear();
        try {
            // --- CORRECCIÓN: Usar la URL del FuncionController ---
            String url = "/funciones?peliculaID=" + peliculaActual.getPeliculaID();

            FuncionDTO[] dtos = ApiClient.getInstancia().get(url, FuncionDTO[].class);

            if (dtos.length == 0) {
                flowHorarios.getChildren().add(new Label("No hay funciones disponibles."));
                return;
            }

            for (FuncionDTO dto : dtos) {
                Funcion f = new Funcion();
                f.setFuncionID(dto.getFuncionID());
                f.setFechaHoraInicio(dto.getFechaHoraInicio());
                f.setNombreSala(dto.getNombreSala());
                f.setPeliculaID(peliculaActual.getPeliculaID());

                flowHorarios.getChildren().add(crearVistaFuncion(f));
            }

        } catch (Exception e) {
            flowHorarios.getChildren().add(new Label("Error de conexión: " + e.getMessage()));
            e.printStackTrace();
        }
    }

    private Button crearVistaFuncion(Funcion funcion) {
        DateTimeFormatter formatoCompleto = DateTimeFormatter.ofPattern("EEE d MMM - h:mm a", new Locale("es", "ES"));

        String texto = funcion.getNombreSala() + "\n" +
                funcion.getFechaHoraInicio().format(formatoCompleto);

        Button btn = new Button(texto);
        btn.getStyleClass().add("button-outline");

        // --- CAMBIOS AQUÍ ---
        btn.setPrefWidth(220);  // Antes 160. Aumentamos a 220 para que quepa todo.
        btn.setPrefHeight(70);  // Antes 60. Un poco más alto para que respire.
        // --------------------

        btn.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
        btn.setWrapText(true);

        btn.setOnAction(event -> {
            GestorSesion.getInstancia().setFuncionSeleccionada(funcion);
            try { App.setRoot("seleccionAsientos"); } catch (IOException e) { e.printStackTrace(); }
        });

        return btn;
    }

    @FXML private void handleVolverAction() throws IOException { App.setRoot("cartelera"); }
}