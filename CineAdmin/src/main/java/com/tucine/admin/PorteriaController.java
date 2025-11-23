package com.tucine.admin;

import com.tucine.admin.service.ApiClient;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URI;
import java.net.http.HttpClient;

public class PorteriaController {

    @FXML private TextField txtCodigo;
    @FXML private Circle circuloEstado;
    @FXML private Label lblEstado, lblDetalle;

    @FXML
    private void handleValidar() {
        String codigoStr = txtCodigo.getText().trim();
        if (codigoStr.isEmpty()) return;

        try {
            // Hacemos la llamada manual al API porque ApiClient.post espera un body y aquí no enviamos body, solo URL
            // O puedes actualizar ApiClient para soportar POST sin body.
            // Haremos un truco rápido usando el ApiClient existente si soporta String como respuesta.

            // URL: /reservas/{id}/validar
            String endpoint = "/reservas/" + codigoStr + "/validar";

            // Enviamos un objeto vacío o null como body
            String respuesta = ApiClient.getInstancia().post(endpoint, "", String.class);

            // SI LLEGAMOS AQUÍ, FUE 200 OK (Luz Verde)
            circuloEstado.setFill(Color.LIMEGREEN);
            lblEstado.setText("¡PASE ADELANTE!");
            lblEstado.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
            lblDetalle.setText(respuesta);

            txtCodigo.clear();

        } catch (Exception e) {
            // SI FALLA (409 Conflict), es Luz Roja
            circuloEstado.setFill(Color.RED);
            lblEstado.setText("¡DENEGADO!");
            lblEstado.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");

            // Limpiar el mensaje de error sucio ("Error 409: ...")
            String msg = e.getMessage().replace("Error 409:", "").trim();
            lblDetalle.setText(msg);

            txtCodigo.selectAll();
        }
    }
}