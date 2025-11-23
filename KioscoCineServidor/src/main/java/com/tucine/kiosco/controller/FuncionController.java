package com.tucine.kiosco.controller;

import com.tucine.kiosco.dto.AsientoDTO;
import com.tucine.kiosco.dto.FuncionDTO;
import com.tucine.kiosco.dto.FuncionRequestDTO;
import com.tucine.kiosco.service.AsientoService;
import com.tucine.kiosco.service.FuncionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/funciones") // <-- IMPORTANTE: Debe decir "/api/funciones"
public class FuncionController {

    @Autowired
    private FuncionService funcionService;

    @Autowired
    private AsientoService asientoService; // ¡El nuevo servicio!

    /**
     * Endpoint para obtener los horarios (funciones) de UNA película.
     * Escucha en: GET /api/funciones?peliculaId=1
     *
     * @param peliculaID El ID de la película (pasado como parámetro).
     * @return Una lista de DTOs de funciones.
     */
    @GetMapping
    public ResponseEntity<List<FuncionDTO>> getFuncionesPorPelicula(
            @RequestParam int peliculaID) {

        List<FuncionDTO> funciones = funcionService.getFuncionesPorPelicula(peliculaID);
        return ResponseEntity.ok(funciones);
    }

    /**
     * ¡NUEVO ENDPOINT!
     * Obtiene el mapa de asientos para UNA función específica.
     * Escucha en: GET /api/funciones/{id}/asientos
     *
     * @param funcionID El ID de la función (desde la URL).
     * @return Una lista de DTOs de asientos con su estado.
     */
    @GetMapping("/{funcionID}/asientos")
    public ResponseEntity<List<AsientoDTO>> getAsientosParaFuncion(
            @PathVariable int funcionID) {

        List<AsientoDTO> asientos = asientoService.getAsientosConEstado(funcionID);
        return ResponseEntity.ok(asientos);
    }

    @PostMapping
    public ResponseEntity<FuncionDTO> crearFuncion(@RequestBody FuncionRequestDTO request) {
        return ResponseEntity.ok(funcionService.crearFuncion(request));
    }
}