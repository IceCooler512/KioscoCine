package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.SalaDTO;
import java.util.List;

// Interfaz
public interface SalaService {
    List<SalaDTO> getTodasLasSalas();
}