package com.tucine.admin;

import com.tucine.admin.dto.ReporteVentasDTO;
import com.tucine.admin.service.ApiClient;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.ComboBox;

public class VistaReportesController {

    @FXML private PieChart pieChartVentas;
    @FXML private ComboBox<String> cmbFiltroTiempo; // El nuevo combo

    @FXML
    private void initialize() {
        // 1. Configurar el Combo
        cmbFiltroTiempo.getItems().addAll("Hoy", "Este Mes", "Histórico Total");

        // Seleccionar por defecto "Histórico"
        cmbFiltroTiempo.getSelectionModel().select("Histórico Total");

        // 2. Escuchar cambios (Listener)
        // Cuando el usuario cambie la opción, recargamos el gráfico
        cmbFiltroTiempo.setOnAction(event -> cargarDatosGrafico());

        // 3. Carga inicial
        cargarDatosGrafico();
    }

    private void cargarDatosGrafico() {
        try {
            // 1. Determinar el código para la API según lo seleccionado
            String seleccion = cmbFiltroTiempo.getValue();
            String parametroAPI = "TOTAL"; // Default

            if ("Hoy".equals(seleccion)) {
                parametroAPI = "HOY";
            } else if ("Este Mes".equals(seleccion)) {
                parametroAPI = "MES";
            }

            // 2. Llamar al servidor CON el parámetro
            String url = "/reportes/ventas-pelicula?periodo=" + parametroAPI;
            ReporteVentasDTO[] datos = ApiClient.getInstancia().get(url, ReporteVentasDTO[].class);

            // 3. Limpiar datos viejos y poner nuevos
            pieChartVentas.getData().clear(); // ¡Importante limpiar antes!

            ObservableList<PieChart.Data> chartData = FXCollections.observableArrayList();

            double totalSuma = 0;

            for (ReporteVentasDTO dto : datos) {
                String etiqueta = dto.getEtiqueta() + " (S/ " + dto.getValor() + ")";
                double valor = dto.getValor().doubleValue();
                chartData.add(new PieChart.Data(etiqueta, valor));
                totalSuma += valor;
            }

            pieChartVentas.setData(chartData);

            // Opcional: Actualizar el título del gráfico con el total
            pieChartVentas.setTitle("Ventas: S/ " + totalSuma);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}