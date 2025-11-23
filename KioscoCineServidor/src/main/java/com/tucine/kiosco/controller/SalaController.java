package com.tucine.kiosco.controller;

import com.tucine.kiosco.dto.SalaDTO;
import com.tucine.kiosco.service.SalaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/salas")
public class SalaController {
    @Autowired
    private SalaService salaService;

    @GetMapping
    public ResponseEntity<List<SalaDTO>> getSalas() {
        return ResponseEntity.ok(salaService.getTodasLasSalas());
    }
}