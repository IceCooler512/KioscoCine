package com.tucine.admin;

import com.tucine.admin.dto.PeliculaDTO;
import com.tucine.admin.service.ApiClient;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.io.IOException;
import java.util.Arrays;

public class VistaPeliculasController {

    @FXML private TableView<PeliculaDTO> tblPeliculas;
    @FXML private TableColumn<PeliculaDTO, Integer> colId;
    @FXML private TableColumn<PeliculaDTO, String> colTitulo;
    @FXML private TableColumn<PeliculaDTO, String> colClasif;
    @FXML private TableColumn<PeliculaDTO, Integer> colDuracion;
    @FXML private TableColumn<PeliculaDTO, String> colEstado;

    // NUEVA COLUMNA
    @FXML private TableColumn<PeliculaDTO, Void> colAcciones;

    @FXML
    private void initialize() {
        // Configurar columnas
        colId.setCellValueFactory(new PropertyValueFactory<>("peliculaID"));
        colTitulo.setCellValueFactory(new PropertyValueFactory<>("titulo"));
        colClasif.setCellValueFactory(new PropertyValueFactory<>("clasificacion"));
        colDuracion.setCellValueFactory(new PropertyValueFactory<>("duracionMinutos"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));

        // --- CONFIGURAR LA COLUMNA DE BOTONES ---
        agregarBotonesAccion();

        // Cargar datos al iniciar
        cargarPeliculas();
    }

    private void agregarBotonesAccion() {
        Callback<TableColumn<PeliculaDTO, Void>, TableCell<PeliculaDTO, Void>> cellFactory = new Callback<>() {
            @Override
            public TableCell<PeliculaDTO, Void> call(final TableColumn<PeliculaDTO, Void> param) {
                return new TableCell<>() {

                    // Crear los botones
                    private final Button btnEditar = new Button("Editar");
                    private final Button btnEliminar = new Button("Eliminar");
                    private final HBox pane = new HBox(5, btnEditar, btnEliminar);

                    {
                        // Estilos
                        btnEditar.setStyle("-fx-background-color: #f39c12; -fx-text-fill: white;");
                        btnEliminar.setStyle("-fx-background-color: #c0392b; -fx-text-fill: white;");

                        // --- ACCIÓN EDITAR ---
                        btnEditar.setOnAction(event -> {
                            PeliculaDTO pelicula = getTableView().getItems().get(getIndex());
                            abrirModalEditar(pelicula);
                        });

                        // --- ACCIÓN ELIMINAR ---
                        btnEliminar.setOnAction(event -> {
                            PeliculaDTO pelicula = getTableView().getItems().get(getIndex());
                            eliminarPelicula(pelicula);
                        });
                    }

                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(pane);
                        }
                    }
                };
            }
        };

        colAcciones.setCellFactory(cellFactory);
    }

    private void abrirModalEditar(PeliculaDTO pelicula) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("formularioPelicula.fxml"));
            Parent root = loader.load();

            // Obtener el controlador para pasarle los datos
            FormularioPeliculaController controller = loader.getController();
            controller.setPelicula(pelicula); // ¡Aquí pasamos la película a editar!

            Stage stage = new Stage();
            stage.setTitle("Editar Película: " + pelicula.getTitulo());
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            handleRefrescar(); // Recargar tabla al cerrar

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void eliminarPelicula(PeliculaDTO pelicula) {
        // Confirmación simple (opcional, pero recomendada)
        System.out.println("Eliminando: " + pelicula.getTitulo());

        try {
            ApiClient.getInstancia().delete("/peliculas/" + pelicula.getPeliculaID());
            handleRefrescar(); // Recargar tabla
        } catch (Exception e) {
            e.printStackTrace();
            // OJO: Si la película tiene funciones o reservas asociadas, la BD lanzará error de FK.
            // Deberías mostrar una alerta: "No se puede eliminar porque tiene funciones activas".
            System.err.println("Error al eliminar (probablemente tiene registros asociados): " + e.getMessage());
        }
    }

    @FXML
    private void handleRefrescar() {
        cargarPeliculas();
    }

    private void cargarPeliculas() {
        try {
            // Pedimos las películas al servidor (usando el filtro de Cartelera por ahora)
            PeliculaDTO[] peliculas = ApiClient.getInstancia().get("/peliculas?estado=Cartelera", PeliculaDTO[].class);
            tblPeliculas.setItems(FXCollections.observableArrayList(Arrays.asList(peliculas)));
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error cargando películas: " + e.getMessage());
        }
    }

    @FXML
    private void handleNuevaPelicula() {
        abrirModal("formularioPelicula.fxml", "Agregar Película");
    }

    @FXML
    private void handleProgramarFuncion() {
        abrirModal("formularioFuncion.fxml", "Programar Función");
    }

    // Método auxiliar para no repetir código al abrir ventanas
    private void abrirModal(String fxml, String titulo) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxml));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));

            // Bloquear la ventana de atrás hasta que se cierre esta
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();

            // Al cerrar, refrescamos la tabla (por si se agregó algo nuevo)
            handleRefrescar();

        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Error al abrir ventana: " + fxml);
        }
    }
}