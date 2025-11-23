package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.LoginRequestDTO;
import com.tucine.kiosco.dto.LoginResponseDTO;
import com.tucine.kiosco.dto.RegistroRequestDTO;
import com.tucine.kiosco.model.Usuario;
import com.tucine.kiosco.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service // (1) Le dice a Spring que esta clase es un "Servicio"
public class AuthServiceImpl implements AuthService {

    // --- Inyección de Dependencias (DI) ---

    // (2) @Autowired: Le pedimos a Spring: "Inyéctame aquí la instancia
    //     del Repositorio de Usuarios que tú administras".
    @Autowired
    private UsuarioRepository usuarioRepository;

    // (3) Inyectamos el PasswordEncoder que creamos en SecurityConfig
    @Autowired
    private PasswordEncoder passwordEncoder;

    // --- Implementación de Métodos ---

    @Override
    public Usuario registrarUsuario(RegistroRequestDTO registroDTO) {

        // Verificación explícita y separada
        if (usuarioRepository.findByEmail(registroDTO.getEmail()).isPresent()) {
            throw new RuntimeException("ERROR_EMAIL: El correo electrónico ya está registrado.");
        }

        if (usuarioRepository.findByDni(registroDTO.getDni()).isPresent()) {
            throw new RuntimeException("ERROR_DNI: El DNI ya está registrado.");
        }

        // 2. Encriptar la contraseña
        String passwordHasheado = passwordEncoder.encode(registroDTO.getPassword());

        // 3. Crear la nueva entidad Usuario
        Usuario nuevoUsuario = new Usuario();
        nuevoUsuario.setEmail(registroDTO.getEmail());
        nuevoUsuario.setPasswordHash(passwordHasheado); // ¡Guardamos el hash!
        nuevoUsuario.setNombre(registroDTO.getNombre());
        nuevoUsuario.setApellido(registroDTO.getApellido());
        nuevoUsuario.setDni(registroDTO.getDni());
        nuevoUsuario.setTelefono(registroDTO.getTelefono());
        nuevoUsuario.setFechaNacimiento(registroDTO.getFechaNacimiento());
        nuevoUsuario.setSexo(registroDTO.getSexo());
        nuevoUsuario.setCiudad(registroDTO.getCiudad());

        // (Valores por defecto)
        nuevoUsuario.setNivelUsuario("Estandar");
        nuevoUsuario.setPuntosLealtad(0);

        // 4. Guardar en la base de datos usando el Repositorio
        // El método .save() es heredado de JpaRepository
        return usuarioRepository.save(nuevoUsuario);
    }

    @Override
    public LoginResponseDTO loginUsuario(LoginRequestDTO loginDTO) {

        // 1. Buscar al usuario por email
        // Usamos el método que creamos en la interfaz del repositorio
        Usuario usuario = usuarioRepository.findByEmail(loginDTO.getEmail())
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas")); // Lanza error si no lo encuentra

        // 2. Verificar la contraseña
        // Usamos el PasswordEncoder para comparar el password plano
        // del DTO contra el hash guardado en la BD.
        if (!passwordEncoder.matches(loginDTO.getPassword(), usuario.getPasswordHash())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        // 3. ¡Éxito! Creamos y devolvemos el DTO de respuesta (sin el hash)
        return new LoginResponseDTO(
                usuario.getUsuarioID(),
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getNivelUsuario()
        );
    }
}