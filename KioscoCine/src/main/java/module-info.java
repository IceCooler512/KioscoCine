module org.example {
    // Módulos base de JavaFX
    requires javafx.controls;
    requires javafx.fxml;

    // Internet y JSON
    requires java.net.http;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;

    // --- ¡AÑADE ESTA LÍNEA! ---
    requires java.desktop;
    // ---------------------------

    opens org.example to javafx.fxml;
    exports org.example;

    opens org.example.model to javafx.base, com.fasterxml.jackson.databind;
    exports org.example.dto;
    opens org.example.dto to com.fasterxml.jackson.databind;
}