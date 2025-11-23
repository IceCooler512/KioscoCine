package com.tucine.kiosco.dto;

// Lo que devolvemos al cliente. ¡Nota la ausencia del hash!
public class LoginResponseDTO {

    private int usuarioID;
    private String nombre;
    private String email;
    private String nivelUsuario;
    // Podríamos añadir un "Token JWT" aquí en el futuro para la seguridad.

    // Constructor para facilitar la creación
    public LoginResponseDTO(int usuarioID, String nombre, String email, String nivelUsuario) {
        this.usuarioID = usuarioID;
        this.nombre = nombre;
        this.email = email;
        this.nivelUsuario = nivelUsuario;
    }

    // Getters y Setters

    public int getUsuarioID() {
        return usuarioID;
    }

    public void setUsuarioID(int usuarioID) {
        this.usuarioID = usuarioID;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNivelUsuario() {
        return nivelUsuario;
    }

    public void setNivelUsuario(String nivelUsuario) {
        this.nivelUsuario = nivelUsuario;
    }
}