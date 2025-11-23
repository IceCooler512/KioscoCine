package org.example;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ToggleButton;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import org.example.dto.PeliculaDTO;
import org.example.model.Pelicula;
import org.example.model.Usuario;
import org.example.service.ApiClient;
import org.example.util.GestorSesion;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;

public class CarteleraController {

    @FXML private Label lblBienvenida;
    @FXML private TilePane gridPeliculas;
    @FXML private ToggleButton btnVerCartelera;
    @FXML private ToggleButton btnVerEstrenos;

    @FXML
    private void initialize() {
        // 1. Saludo
        Usuario usuario = GestorSesion.getInstancia().getUsuarioLogueado();
        if (usuario != null) {
            lblBienvenida.setText("Hola, " + usuario.getNombre());
        }

        // 2. Cargar Cartelera por defecto
        mostrarCartelera();
    }

    // --- Métodos de Navegación ---

    @FXML
    private void mostrarCartelera() {
        cargarPeliculas("Cartelera");
    }

    @FXML
    private void mostrarEstrenos() {
        cargarPeliculas("Proximamente"); // O "Estreno", según tu BD
    }

    // --- Lógica de Carga ---

    private void cargarPeliculas(String estado) {
        gridPeliculas.getChildren().clear();
        try {
            PeliculaDTO[] dtos = ApiClient.getInstancia().get("/peliculas?estado=" + estado, PeliculaDTO[].class);
            List<PeliculaDTO> peliculas = Arrays.asList(dtos);

            if (peliculas.isEmpty()) {
                Label vacio = new Label("No hay películas disponibles en esta categoría.");
                vacio.setStyle("-fx-text-fill: gray; -fx-font-size: 18px;");
                gridPeliculas.getChildren().add(vacio);
                return;
            }

            for (PeliculaDTO dto : peliculas) {
                Pelicula p = new Pelicula();
                p.setPeliculaID(dto.getPeliculaID());
                p.setTitulo(dto.getTitulo());
                p.setRutaPoster(dto.getRutaPoster());
                p.setSinopsis(dto.getSinopsis());
                p.setClasificacion(dto.getClasificacion());
                p.setDuracionMinutos(dto.getDuracionMinutos());

                gridPeliculas.getChildren().add(crearTarjetaPelicula(p));
            }
        } catch (Exception e) {
            e.printStackTrace();
            gridPeliculas.getChildren().add(new Label("Error de conexión."));
        }
    }

    private VBox crearTarjetaPelicula(Pelicula pelicula) {
        // 1. Contenedor principal (Tarjeta)
        VBox tarjeta = new VBox(10);
        tarjeta.setAlignment(Pos.TOP_CENTER);
        tarjeta.getStyleClass().add("movie-card"); // Clase CSS definida antes
        // Tamaño fijo para que se vean uniformes
        tarjeta.setPrefWidth(200);
        tarjeta.setPrefHeight(320);
        tarjeta.setMaxWidth(200);
        tarjeta.setMaxHeight(320);

        // 2. Imagen (Poster)
        ImageView posterView = new ImageView();
        try (InputStream is = getClass().getResourceAsStream("/img/posters/" + pelicula.getRutaPoster())) {
            posterView.setImage(is != null ? new Image(is) : new Image(getClass().getResourceAsStream("/img/default_poster.png")));
        } catch (Exception e) {
            try { posterView.setImage(new Image(getClass().getResourceAsStream("/img/default_poster.png"))); } catch(Exception ex){}
        }

        posterView.setFitWidth(200);  // Ancho completo de la tarjeta
        posterView.setFitHeight(280); // Alto de la imagen
        posterView.setPreserveRatio(false); // Llenar el espacio

        // Recortar esquinas superiores de la imagen (opcional, se ve mejor con clip)
        javafx.scene.shape.Rectangle clip = new javafx.scene.shape.Rectangle(200, 280);
        clip.setArcWidth(15);
        clip.setArcHeight(15);
        posterView.setClip(clip);


        // 3. Título (Debajo de la imagen)
        Label titulo = new Label(pelicula.getTitulo());
        titulo.setFont(Font.font("System", FontWeight.BOLD, 14));
        titulo.setStyle("-fx-text-fill: white;");
        titulo.setWrapText(true);
        titulo.setAlignment(Pos.CENTER);
        titulo.setPadding(new javafx.geometry.Insets(0, 5, 5, 5)); // Padding interno

        tarjeta.getChildren().addAll(posterView, titulo);

        // 4. Acción al hacer clic
        tarjeta.setOnMouseClicked(event -> {
            GestorSesion.getInstancia().setPeliculaSeleccionada(pelicula);
            try {
                App.setRoot("detallePelicula");
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        return tarjeta;
    }

    @FXML private void handleMiPerfilAction() throws IOException { App.setRoot("perfil"); }
    @FXML private void handleCerrarSesionAction() throws IOException {
        GestorSesion.getInstancia().cerrarSesion();
        App.setRoot("login");
    }
}