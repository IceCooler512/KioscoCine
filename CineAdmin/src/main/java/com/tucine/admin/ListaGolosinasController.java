package com.tucine.admin;

import com.tucine.admin.dto.GolosinaDTO;
import com.tucine.admin.service.ApiClient;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Optional;

public class ListaGolosinasController {

    @FXML private TableView<GolosinaDTO> tblGolosinas;
    @FXML private TableColumn<GolosinaDTO, Integer> colId;
    @FXML private TableColumn<GolosinaDTO, String> colNombre;
    @FXML private TableColumn<GolosinaDTO, BigDecimal> colPrecio;
    @FXML private TableColumn<GolosinaDTO, String> colTipo;

    // Nuevas columnas
    @FXML private TableColumn<GolosinaDTO, Integer> colStock;
    @FXML private TableColumn<GolosinaDTO, Void> colAccion;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("productoID"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock")); // Mapear Stock

        // Configurar el botón de "Reabastecer"
        agregarBotonReabastecer();

        cargarDatos();
    }

    private void agregarBotonReabastecer() {
        colAccion.setCellFactory(new Callback<>() {
            @Override
            public TableCell<GolosinaDTO, Void> call(final TableColumn<GolosinaDTO, Void> param) {
                return new TableCell<>() {
                    private final Button btnAdd = new Button("+ Stock");

                    {
                        btnAdd.setStyle("-fx-background-color: #e67e22; -fx-text-fill: white; -fx-font-weight: bold;");
                        btnAdd.setOnAction(event -> {
                            GolosinaDTO producto = getTableView().getItems().get(getIndex());
                            mostrarDialogoStock(producto);
                        });
                    }

                    @Override
                    public void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            setGraphic(btnAdd);
                        }
                    }
                };
            }
        });
    }

    private void mostrarDialogoStock(GolosinaDTO producto) {
        // Crear un diálogo simple para pedir un número
        TextInputDialog dialog = new TextInputDialog("50");
        dialog.setTitle("Reabastecer Inventario");
        dialog.setHeaderText("Agregar stock a: " + producto.getNombre());
        dialog.setContentText("Cantidad a ingresar:");

        Optional<String> result = dialog.showAndWait();

        result.ifPresent(cantidadStr -> {
            try {
                int cantidad = Integer.parseInt(cantidadStr);
                if (cantidad <= 0) {
                    mostrarAlerta("La cantidad debe ser mayor a 0.");
                    return;
                }

                // Llamar al Servidor (PUT)
                // URL: /golosinas/1/stock?cantidad=50
                String endpoint = "/golosinas/" + producto.getProductoID() + "/stock?cantidad=" + cantidad;

                // Nota: Usamos el método 'put' genérico. Si no lo tienes en ApiClient,
                // puedes usar 'post' si cambias el controller, pero lo ideal es PUT.
                // Asegúrate de tener el método put() en ApiClient (lo hicimos en pasos anteriores).
                ApiClient.getInstancia().put(endpoint, null, GolosinaDTO.class);

                // Refrescar la tabla
                handleRefrescar();

            } catch (NumberFormatException e) {
                mostrarAlerta("Por favor ingresa un número válido.");
            } catch (Exception e) {
                mostrarAlerta("Error al actualizar: " + e.getMessage());
                e.printStackTrace();
            }
        });
    }

    private void mostrarAlerta(String mensaje) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Información");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    @FXML
    private void handleRefrescar() { cargarDatos(); }

    private void cargarDatos() {
        try {
            GolosinaDTO[] lista = ApiClient.getInstancia().get("/golosinas", GolosinaDTO[].class);
            tblGolosinas.setItems(FXCollections.observableArrayList(Arrays.asList(lista)));
        } catch (Exception e) { e.printStackTrace(); }
    }

    @FXML
    private void handleNuevo() {
        // ... (Tu código existente para abrir la ventana de nuevo producto) ...
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("formularioGolosina.fxml"));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle("Nuevo Producto");
            stage.setScene(new Scene(root));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            handleRefrescar();
        } catch (IOException e) { e.printStackTrace(); }
    }
}