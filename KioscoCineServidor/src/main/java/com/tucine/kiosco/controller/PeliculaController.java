package com.tucine.kiosco.controller;

import com.tucine.kiosco.dto.PeliculaDTO;
import com.tucine.kiosco.service.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tucine.kiosco.dto.FuncionDTO;
import com.tucine.kiosco.service.FuncionService;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/peliculas") // Todas las URLs aquí empiezan con /api/peliculas
public class PeliculaController {

    @Autowired
    private PeliculaService peliculaService;

    @Autowired
    private FuncionService funcionService;

    /**
     * Endpoint para obtener películas filtradas por estado.
     * Escucha en: GET /api/peliculas?estado=Cartelera
     *
     * @param estado El parámetro de la URL (ej: "Cartelera" o "Proximamente")
     * @return Una lista de DTOs de películas.
     */
    @GetMapping
    public ResponseEntity<List<PeliculaDTO>> getPeliculasPorEstado(
            @RequestParam(name = "estado") String estado) {

        // 1. Llama al servicio para obtener los datos
        List<PeliculaDTO> peliculas = peliculaService.getPeliculasPorEstado(estado);

        // 2. Devuelve 200 OK con la lista de películas en el cuerpo
        return ResponseEntity.ok(peliculas);
    }

    @PostMapping
    public ResponseEntity<PeliculaDTO> crearPelicula(@RequestBody PeliculaDTO peliculaDTO) {
        PeliculaDTO nuevaPelicula = peliculaService.crearPelicula(peliculaDTO);
        return ResponseEntity.ok(nuevaPelicula);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PeliculaDTO> actualizarPelicula(@PathVariable int id, @RequestBody PeliculaDTO dto) {
        return ResponseEntity.ok(peliculaService.actualizarPelicula(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPelicula(@PathVariable int id) {
        peliculaService.eliminarPelicula(id);
        return ResponseEntity.noContent().build();
    }
}