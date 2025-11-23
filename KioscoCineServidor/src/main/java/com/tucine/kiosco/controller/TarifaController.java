package com.tucine.kiosco.controller;
import com.tucine.kiosco.dto.TarifaDTO;
import com.tucine.kiosco.repository.TarifaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/tarifas")
public class TarifaController {
    @Autowired private TarifaRepository tarifaRepository;

    @GetMapping
    public ResponseEntity<List<TarifaDTO>> getTarifas() {
        List<TarifaDTO> tarifas = tarifaRepository.findAll().stream()
                .map(t -> new TarifaDTO(t.getTarifaID(), t.getNombre(), t.getPrecio()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(tarifas);
    }
}