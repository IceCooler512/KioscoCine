package com.tucine.kiosco.repository;

import com.tucine.kiosco.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository // Le dice a Spring que esta es una interfaz de acceso a datos
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    // JpaRepository<[ClaseDeTuEntidad], [TipoDeTuLlavePrimaria]>

    // --- ¡Magia de Spring Data JPA! ---
    // No necesitamos escribir la consulta.
    // Spring entiende este nombre de método y automáticamente
    // crea la consulta: "SELECT * FROM Usuarios WHERE Email = ?"
    Optional<Usuario> findByEmail(String email);

    // También podemos crear un método para DNI
    Optional<Usuario> findByDni(String dni);
}