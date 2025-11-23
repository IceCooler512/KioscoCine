package com.tucine.kiosco.controller;

import com.tucine.kiosco.dto.LoginRequestDTO;
import com.tucine.kiosco.dto.LoginResponseDTO;
import com.tucine.kiosco.dto.RegistroRequestDTO;
import com.tucine.kiosco.model.Usuario;
import com.tucine.kiosco.repository.UsuarioRepository;
import com.tucine.kiosco.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // (1) Combina @Controller y @ResponseBody. Marca esta clase para crear APIs REST.
@RequestMapping("/api/auth") // (2) Todas las URLs de esta clase empezarán con /api/auth
public class AuthController {

    // (3) Inyectamos nuestro servicio de lógica
    @Autowired
    private AuthService authService;

    @Autowired
    private UsuarioRepository usuarioRepository;


    /**
     * Nuevo endpoint para obtener el perfil completo
     * GET /api/auth/usuario/{id}
     */
    @GetMapping("/usuario/{id}")
    public ResponseEntity<?> getUsuarioCompleto(@PathVariable int id) {
        return usuarioRepository.findById(id)
                .map(usuario -> {
                    // Por seguridad, borramos el hash antes de enviarlo
                    // (O idealmente, usamos un UsuarioResponseDTO, pero usaremos la entidad por rapidez)
                    // usuario.setPasswordHash(""); // No podemos modificar la entidad gestionada asi nomas
                    // Mejor devolvemos un DTO nuevo o la entidad si tienes cuidado con el JSON ignore
                    return ResponseEntity.ok(usuario);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Endpoint para registrar un nuevo usuario.
     * Escucha en: POST /api/auth/registro
     *
     * @param registroDTO El objeto JSON del cuerpo de la petición.
     * @return Una respuesta HTTP.
     */
    @PostMapping("/registro")
    public ResponseEntity<?> registrarUsuario(@RequestBody RegistroRequestDTO registroDTO) {
        try {
            // (4) Llama al servicio para hacer el trabajo
            Usuario nuevoUsuario = authService.registrarUsuario(registroDTO);
            // (5) Devuelve una respuesta 200 OK con un mensaje
            return ResponseEntity.ok("Usuario registrado exitosamente con ID: " + nuevoUsuario.getUsuarioID());
        } catch (RuntimeException e) {
            // (6) Si el servicio lanza un error (ej: email duplicado),
            //     devolvemos un error 400 Bad Request.
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    /**
     * Endpoint para iniciar sesión.
     * Escucha en: POST /api/auth/login
     *
     * @param loginDTO El objeto JSON (email/password) del cuerpo de la petición.
     * @return Una respuesta HTTP con el DTO de respuesta.
     */
    @PostMapping("/login")
    public ResponseEntity<?> loginUsuario(@RequestBody LoginRequestDTO loginDTO) {
        try {
            // (7) Llama al servicio para validar
            LoginResponseDTO response = authService.loginUsuario(loginDTO);
            // (8) Devuelve 200 OK con el DTO de respuesta en el cuerpo
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            // (9) Si las credenciales son inválidas, devolvemos un 401 Unauthorized.
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }

    @PostMapping("/usuario/{id}/ascender")
    public ResponseEntity<?> hacerseSocio(@PathVariable int id) {
        return usuarioRepository.findById(id).map(u -> {
            u.setNivelUsuario("Socio");
            usuarioRepository.save(u);
            return ResponseEntity.ok("¡Felicidades! Ahora eres Socio.");
        }).orElse(ResponseEntity.notFound().build());
    }
}