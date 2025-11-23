package org.example;

import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import org.example.dto.GolosinaDTO;
import org.example.model.Asiento;
import org.example.model.Productos_Golosinas;
import org.example.service.ApiClient;
import org.example.util.GestorSesion;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class GolosinasController {

    @FXML private TilePane tilePaneGolosinas;
    @FXML private Label lblResumenBoletos, lblTotalBoletos, lblTotalGeneral;
    @FXML private VBox vboxResumenGolosinas;

    private Map<Productos_Golosinas, Integer> carrito;
    private double totalBoletos = 0;

    // Formateador de moneda (S/ 10.00)
    private NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("es", "PE"));

    @FXML
    private void initialize() {
        // 1. Inicializar carrito
        carrito = new HashMap<>();
        GestorSesion.getInstancia().setCarritoGolosinas(carrito);

        // 2. Calcular total de boletos (Precio Dinámico)
        Map<Asiento, BigDecimal> asientos = GestorSesion.getInstancia().getAsientosSeleccionados();
        if (asientos != null) {
            totalBoletos = asientos.values().stream()
                    .mapToDouble(BigDecimal::doubleValue)
                    .sum();
            lblResumenBoletos.setText(asientos.size() + " Boleto(s)");
        } else {
            lblResumenBoletos.setText("0 Boleto(s)");
        }

        lblTotalBoletos.setText(currencyFormatter.format(totalBoletos));

        // 3. Cargar productos y actualizar resumen
        cargarProductos();
        actualizarResumen();
    }

    private void cargarProductos() {
        tilePaneGolosinas.getChildren().clear();
        try {
            // Llamada al servidor para obtener golosinas
            GolosinaDTO[] dtos = ApiClient.getInstancia().get("/golosinas", GolosinaDTO[].class);

            for (GolosinaDTO dto : dtos) {
                Productos_Golosinas p = new Productos_Golosinas();
                p.setProductoID(dto.getProductoID());
                p.setNombre(dto.getNombre());
                p.setPrecio(dto.getPrecio().doubleValue());
                p.setTipo(dto.getTipo());
                p.setRutaImagen(dto.getRutaImagen());
                p.setStock(dto.getStock()); // Importante: Seteamos el stock que viene del DTO

                tilePaneGolosinas.getChildren().add(crearVistaProducto(p));
            }
        } catch (Exception e) {
            e.printStackTrace();
            tilePaneGolosinas.getChildren().add(new Label("Error de conexión al cargar productos."));
        }
    }

    private VBox crearVistaProducto(Productos_Golosinas p) {
        VBox vbox = new VBox(10);
        // --- CAMBIO: Usar clase CSS ---
        vbox.getStyleClass().add("product-card");
        vbox.setPrefWidth(200);
        vbox.setMinWidth(200);

        // Imagen
        ImageView imgView = new ImageView();
        try (InputStream is = getClass().getResourceAsStream("/img/food/" + p.getRutaImagen())) {
            imgView.setImage(is != null ? new Image(is) : new Image(getClass().getResourceAsStream("/img/default_poster.png")));
        } catch (Exception e) {
            try { imgView.setImage(new Image(getClass().getResourceAsStream("/img/default_poster.png"))); } catch(Exception ex){}
        }
        imgView.setFitHeight(120);
        imgView.setFitWidth(120);
        imgView.setPreserveRatio(true);

        // Textos
        Label lblNombre = new Label(p.getNombre());
        lblNombre.setFont(Font.font("System", FontWeight.BOLD, 14));
        lblNombre.setStyle("-fx-text-fill: white; -fx-wrap-text: true; -fx-text-alignment: CENTER;");

        Label lblPrecio = new Label(currencyFormatter.format(p.getPrecio()));
        lblPrecio.setStyle("-fx-text-fill: #f39c12; -fx-font-size: 16px; -fx-font-weight: bold;");

        // Stock y Spinner (igual que antes)
        Label lblStock = new Label("Stock: " + p.getStock());
        // ... (lógica de colores de stock igual) ...
        if (p.getStock() < 5) lblStock.setStyle("-fx-text-fill: #e74c3c;");
        else lblStock.setStyle("-fx-text-fill: #95a5a6;");

        int maxVenta = Math.min(10, p.getStock());
        Spinner<Integer> spinner = new Spinner<>(0, maxVenta, 0);
        spinner.setPrefWidth(80);
        if (p.getStock() <= 0) {
            spinner.setDisable(true);
            lblStock.setText("AGOTADO");
        }

        spinner.valueProperty().addListener((obs, old, val) -> {
            if (val > 0) carrito.put(p, val); else carrito.remove(p);
            actualizarResumen();
        });

        vbox.getChildren().addAll(imgView, lblNombre, lblPrecio, lblStock, spinner);
        return vbox;
    }

    private void actualizarResumen() {
        vboxResumenGolosinas.getChildren().clear();
        double totalGolosinas = 0;

        if (carrito.isEmpty()) {
            Label vacio = new Label("Ninguna golosina seleccionada.");
            vacio.setStyle("-fx-text-fill: gray;");
            vboxResumenGolosinas.getChildren().add(vacio);
        } else {
            for (Map.Entry<Productos_Golosinas, Integer> entry : carrito.entrySet()) {
                double sub = entry.getKey().getPrecio() * entry.getValue();
                totalGolosinas += sub;

                Label item = new Label(entry.getValue() + "x " + entry.getKey().getNombre() + " (" + currencyFormatter.format(sub) + ")");
                item.setStyle("-fx-text-fill: white;");
                vboxResumenGolosinas.getChildren().add(item);
            }
        }
        lblTotalGeneral.setText(currencyFormatter.format(totalBoletos + totalGolosinas));
    }

    @FXML
    private void handleContinuarPagoAction() throws IOException {
        // El carrito ya está actualizado en la sesión porque es la misma referencia
        App.setRoot("pago");
    }

    @FXML
    private void handleVolverAction() throws IOException {
        App.setRoot("seleccionAsientos");
    }
}