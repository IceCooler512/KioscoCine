package com.tucine.admin.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

public class ApiClient {

    // La dirección de tu servidor Spring Boot
    private static final String BASE_URL = "http://localhost:8080/api";

    private final HttpClient client;
    private final ObjectMapper objectMapper; // El convertidor de JSON

    // Singleton: Una única instancia para toda la app
    private static ApiClient instancia;

    private ApiClient() {
        this.client = HttpClient.newHttpClient();
        this.objectMapper = new ObjectMapper();
        // Registrar el módulo para manejar Fechas (LocalDateTime) correctamente
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    public static synchronized ApiClient getInstancia() {
        if (instancia == null) {
            instancia = new ApiClient();
        }
        return instancia;
    }

    /**
     * Método genérico para peticiones POST.
     * Envía un objeto (requestBody) y espera recibir otro objeto (responseClass).
     */
    public <T, R> R post(String endpoint, T requestBody, Class<R> responseClass) throws Exception {
        // 1. Convertir el objeto Java a texto JSON
        String jsonBody = objectMapper.writeValueAsString(requestBody);

        // 2. Construir la petición
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + endpoint))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody, StandardCharsets.UTF_8))
                .build();

        // 3. Enviar y recibir respuesta
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        // 4. Verificar errores
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            // Si el servidor devuelve texto (ej: "Usuario registrado"), no intentamos parsear a JSON si no es necesario
            if (responseClass == String.class) {
                return responseClass.cast(response.body());
            }
            // Convertir JSON de respuesta a Objeto Java
            return objectMapper.readValue(response.body(), responseClass);
        } else {
            // Si hay error (400, 401, 500), lanzamos excepción con el mensaje del servidor
            throw new RuntimeException("Error " + response.statusCode() + ": " + response.body());
        }
    }

    /**
     * Método genérico para peticiones GET.
     * Espera recibir un objeto (responseClass).
     */
    public <R> R get(String endpoint, Class<R> responseClass) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + endpoint))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            return objectMapper.readValue(response.body(), responseClass);
        } else {
            throw new RuntimeException("Error " + response.statusCode() + ": " + response.body());
        }
    }

    // Getter para el ObjectMapper por si necesitamos hacer conversiones manuales (Listas)
    public ObjectMapper getObjectMapper() {
        return objectMapper;
    }

    // --- NUEVOS MÉTODOS PARA EDITAR Y BORRAR ---

    /**
     * Método para peticiones PUT (Actualizar).
     */
    public <T, R> R put(String endpoint, T requestBody, Class<R> responseClass) throws Exception {
        String jsonBody = objectMapper.writeValueAsString(requestBody);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + endpoint))
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(jsonBody, StandardCharsets.UTF_8))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            return objectMapper.readValue(response.body(), responseClass);
        } else {
            throw new RuntimeException("Error " + response.statusCode() + ": " + response.body());
        }
    }

    /**
     * Método para peticiones DELETE (Eliminar).
     */
    public void delete(String endpoint) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + endpoint))
                .DELETE()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            // Éxito, no devolvemos nada
        } else {
            throw new RuntimeException("Error " + response.statusCode() + ": " + response.body());
        }
    }
}