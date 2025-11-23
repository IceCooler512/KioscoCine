package com.tucine.kiosco.model;

import jakarta.persistence.*; // ¡Importante! Usa jakarta.persistence
import java.time.LocalDate;

@Entity // (1) Le dice a JPA que esta clase es una Entidad.
@Table(name = "Usuarios") // (2) Le dice a JPA a qué tabla se mapea.
public class Usuario {

    @Id // (3) Marca cuál es la llave primaria (Primary Key).
    @GeneratedValue(strategy = GenerationType.IDENTITY) // (4) Le dice a JPA que la BD genera este ID (IDENTITY(1,1)).
    @Column(name = "UsuarioID") // (5) Mapea este atributo a la columna "UsuarioID".
    private int usuarioID;

    @Column(name = "Email", unique = true, nullable = false) // Podemos añadir reglas
    private String email;

    @Column(name = "PasswordHash", nullable = false)
    private String passwordHash; // Este se queda aquí, pero NUNCA saldrá del servidor.

    @Column(name = "Nombre")
    private String nombre;

    @Column(name = "Apellido")
    private String apellido;

    @Column(name = "DNI", unique = true)
    private String dni;

    @Column(name = "Telefono")
    private String telefono;

    @Column(name = "FechaNacimiento")
    private LocalDate fechaNacimiento;

    @Column(name = "Sexo", columnDefinition = "CHAR(1)")
    private String sexo;

    @Column(name = "Ciudad")
    private String ciudad;

    @Column(name = "NivelUsuario")
    private String nivelUsuario;

    @Column(name = "PuntosLealtad")
    private int puntosLealtad;

    // (JPA requiere un constructor vacío)
    public Usuario() {
    }

    // (Genera todos los Getters y Setters)
    // ¡PRO-TIP! En IntelliJ: Alt + Insert -> Getters and Setters -> Seleccionar todo

    // ... (Getters y Setters para todos los campos) ...

    public int getUsuarioID() {
        return usuarioID;
    }

    public void setUsuarioID(int usuarioID) {
        this.usuarioID = usuarioID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getNivelUsuario() {
        return nivelUsuario;
    }

    public void setNivelUsuario(String nivelUsuario) {
        this.nivelUsuario = nivelUsuario;
    }

    public int getPuntosLealtad() {
        return puntosLealtad;
    }

    public void setPuntosLealtad(int puntosLealtad) {
        this.puntosLealtad = puntosLealtad;
    }
}