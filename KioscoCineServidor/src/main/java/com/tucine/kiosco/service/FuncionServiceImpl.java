package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.FuncionDTO;
import com.tucine.kiosco.dto.FuncionRequestDTO;
import com.tucine.kiosco.model.Funcion;
import com.tucine.kiosco.model.Sala;
import com.tucine.kiosco.repository.FuncionRepository;
import com.tucine.kiosco.repository.SalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FuncionServiceImpl implements FuncionService {

    // 1. Inyectamos ambos repositorios
    @Autowired
    private FuncionRepository funcionRepository;

    @Autowired
    private SalaRepository salaRepository; // Necesitamos este para obtener el nombre

    @Override
    public List<FuncionDTO> getFuncionesPorPelicula(int peliculaID) {
        // Usamos el nuevo método con filtro de fecha
        List<Funcion> funciones = funcionRepository.findProximasFunciones(peliculaID);

        return funciones.stream().map(this::convertirA_DTO).collect(Collectors.toList());
    }

    @Override
    public FuncionDTO crearFuncion(FuncionRequestDTO request) {
        Funcion nuevaFuncion = new Funcion();
        nuevaFuncion.setPeliculaID(request.getPeliculaID());
        nuevaFuncion.setSalaID(request.getSalaID());
        nuevaFuncion.setFechaHoraInicio(request.getFechaHoraInicio());

        // Guardar
        Funcion guardada = funcionRepository.save(nuevaFuncion);

        // Obtener nombre de sala para el DTO de respuesta
        String nombreSala = salaRepository.findById(request.getSalaID())
                .map(s -> s.getNombre()).orElse("Desconocida");

        return new FuncionDTO(guardada.getFuncionID(), guardada.getFechaHoraInicio(), nombreSala);
    }

    /**
     * Método de ayuda para la conversión.
     * Aquí es donde "enriquecemos" la entidad Funcion con datos de Sala.
     */
    private FuncionDTO convertirA_DTO(Funcion funcion) {

        // 4. Por cada función, buscamos el nombre de su sala
        String nombreSala = salaRepository.findById(funcion.getSalaID())
                .map(Sala::getNombre) // Si la sala existe, obtén su nombre
                .orElse("Sala Desconocida"); // Si no (error de datos), pon un default

        // 5. Creamos el DTO con la información combinada
        return new FuncionDTO(
                funcion.getFuncionID(),
                funcion.getFechaHoraInicio(),
                nombreSala
        );
    }


}