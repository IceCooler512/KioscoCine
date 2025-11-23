package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;

/**
 * JavaFX App - Cliente Kiosco
 */
public class App extends Application {

    private static Scene scene;
    private static Stage primaryStage; // Guardamos referencia al Stage

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;

        // 1. Configuración KIOSCO: Quitar bordes del sistema operativo
        stage.initStyle(StageStyle.UNDECORATED);

        // Cargar la vista inicial
        scene = new Scene(loadFXML("login")); // No definimos tamaño, será full screen

        // 2. Cargar Hoja de Estilos Maestra
        String css = this.getClass().getResource("estilos.css").toExternalForm();
        scene.getStylesheets().add(css);

        // 3. Atajo de Emergencia: Presionar ESC para cerrar la app
        // (Necesario porque ya no tenemos botón X)
        scene.addEventHandler(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                System.out.println("Cerrando aplicación...");
                System.exit(0);
            }
        });

        stage.setTitle("CineRama Kiosco");
        stage.setScene(scene);

        // 4. Forzar Pantalla Completa
        stage.setFullScreen(true);
        stage.setFullScreenExitHint(""); // Quitar el mensaje "Presione ESC para salir"

        stage.show();
    }

    public static void setRoot(String fxml) throws IOException {
        Parent root = loadFXML(fxml);
        scene.setRoot(root);
    }

    private static Parent loadFXML(String fxml) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
        return fxmlLoader.load();
    }

    public static void main(String[] args) {
        launch();
    }
}