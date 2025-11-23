module com.tucine.admin { // O el nombre de tu módulo
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires com.fasterxml.jackson.databind;
    requires com.fasterxml.jackson.datatype.jsr310;

    opens com.tucine.admin to javafx.fxml;
    exports com.tucine.admin;

    // Permite acceso a los DTOs (que copiaremos en un momento)
    exports com.tucine.admin.dto;
    opens com.tucine.admin.dto to com.fasterxml.jackson.databind;

    // Permite acceso a los Modelos (para las tablas)
    exports com.tucine.admin.model;
    opens com.tucine.admin.model to javafx.base;
}