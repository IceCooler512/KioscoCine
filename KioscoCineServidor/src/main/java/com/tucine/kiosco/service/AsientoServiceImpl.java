package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.AsientoDTO;
import com.tucine.kiosco.model.Asiento;
import com.tucine.kiosco.model.DetalleReserva;
import com.tucine.kiosco.model.Funcion;
import com.tucine.kiosco.repository.AsientoRepository;
import com.tucine.kiosco.repository.DetalleReservaRepository;
import com.tucine.kiosco.repository.FuncionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class AsientoServiceImpl implements AsientoService {

    // 1. Inyectamos todos los repositorios que necesitamos
    @Autowired
    private AsientoRepository asientoRepository;

    @Autowired
    private DetalleReservaRepository detalleReservaRepository;

    @Autowired
    private FuncionRepository funcionRepository;

    @Override
    public List<AsientoDTO> getAsientosConEstado(int funcionID) {

        // 2. Primero, buscamos la función para saber en qué sala es.
        Funcion funcion = funcionRepository.findById(funcionID)
                .orElseThrow(() -> new RuntimeException("Función no encontrada con ID: " + funcionID));

        int salaID = funcion.getSalaID();

        // 3. Obtenemos la "plantilla" de la sala: TODOS los asientos
        List<Asiento> todosLosAsientos = asientoRepository.findBySalaID(salaID);

        // 4. Obtenemos los detalles de reserva (asientos ocupados)
        //    usando la consulta JPQL que creamos en el repositorio.
        List<DetalleReserva> detallesOcupados =
                detalleReservaRepository.findAsientosOcupadosPorFuncion(funcionID);

        // 5. Para una búsqueda rápida, metemos los IDs de los asientos
        //    ocupados en un Set (un conjunto).
        Set<Integer> idsAsientosOcupados = detallesOcupados.stream()
                .map(detalle -> detalle.getAsiento().getAsientoID())
                .collect(Collectors.toSet());

        // 6. Mapeamos la lista de "todosLosAsientos" a DTOs.
        //    Por cada asiento, verificamos si su ID está en el Set de "ocupados".
        return todosLosAsientos.stream()
                .map(asiento -> {
                    String estado = idsAsientosOcupados.contains(asiento.getAsientoID())
                            ? "Ocupado"
                            : "Libre";

                    return new AsientoDTO(
                            asiento.getAsientoID(),
                            asiento.getFila(),
                            asiento.getNumero(),
                            estado
                    );
                })
                .collect(Collectors.toList());
    }
}