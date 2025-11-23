package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.LoginRequestDTO;
import com.tucine.kiosco.dto.LoginResponseDTO;
import com.tucine.kiosco.dto.RegistroRequestDTO;
import com.tucine.kiosco.model.Usuario;

public interface AuthService {

    /**
     * Registra un nuevo usuario en el sistema.
     * @param registroDTO Los datos del formulario de registro.
     * @return El objeto Usuario que fue creado.
     */
    Usuario registrarUsuario(RegistroRequestDTO registroDTO);

    /**
     * Valida las credenciales de un usuario y devuelve una respuesta.
     * @param loginDTO Los datos (email/password) del formulario de login.
     * @return Un DTO con la información segura del usuario (sin password).
     */
    LoginResponseDTO loginUsuario(LoginRequestDTO loginDTO);
}