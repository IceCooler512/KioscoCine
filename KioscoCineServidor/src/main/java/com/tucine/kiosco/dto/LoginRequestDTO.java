package com.tucine.kiosco.dto;

// Esta clase no tiene anotaciones de JPA. Es un POJO simple.
public class LoginRequestDTO {

    private String email;
    private String password; // Contraseña en texto plano

    // Getters y Setters

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}