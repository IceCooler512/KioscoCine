package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.SalaDTO;
import com.tucine.kiosco.repository.SalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SalaServiceImpl implements SalaService {
    @Autowired
    private SalaRepository salaRepository;

    @Override
    public List<SalaDTO> getTodasLasSalas() {
        return salaRepository.findAll().stream()
                .map(s -> new SalaDTO(s.getSalaID(), s.getNombre()))
                .collect(Collectors.toList());
    }
}