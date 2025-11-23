package com.tucine.kiosco.controller;

import com.tucine.kiosco.dto.GolosinaDTO;
import com.tucine.kiosco.service.GolosinaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/golosinas")
public class GolosinaController {

    @Autowired
    private GolosinaService golosinaService;

    /**
     * Endpoint para obtener la lista de todas las golosinas.
     * Escucha en: GET /api/golosinas
     *
     * @return Una lista de DTOs de golosinas.
     */
    @GetMapping
    public ResponseEntity<List<GolosinaDTO>> getGolosinas() {
        List<GolosinaDTO> golosinas = golosinaService.getGolosinas();
        return ResponseEntity.ok(golosinas);
    }

    @PostMapping
    public ResponseEntity<GolosinaDTO> crearGolosina(@RequestBody GolosinaDTO golosinaDTO) {
        return ResponseEntity.ok(golosinaService.crearGolosina(golosinaDTO));
    }

    /**
     * Endpoint para sumar stock.
     * PUT /api/golosinas/{id}/stock?cantidad=50
     */
    @PutMapping("/{id}/stock")
    public ResponseEntity<GolosinaDTO> agregarStock(
            @PathVariable int id,
            @RequestParam int cantidad) {

        return ResponseEntity.ok(golosinaService.agregarStock(id, cantidad));
    }
}