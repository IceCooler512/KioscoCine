package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.PeliculaDTO;
import com.tucine.kiosco.model.Pelicula;
import com.tucine.kiosco.repository.PeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service // Marca esta clase como un Servicio de Spring
public class PeliculaServiceImpl implements PeliculaService {

    // 1. Inyectamos el Repositorio de Películas
    @Autowired
    private PeliculaRepository peliculaRepository;

    @Override
    public List<PeliculaDTO> getPeliculasPorEstado(String estado) {

        // 2. Usamos el "Query Method" que definimos en el repositorio.
        // Spring Data JPA crea el SQL: "SELECT * FROM Peliculas WHERE Estado = ?"
        List<Pelicula> peliculas = peliculaRepository.findByEstado(estado);

        // 3. Convertimos (mapeamos) la lista de Entidades (Pelicula)
        //    a una lista de DTOs (PeliculaDTO) para enviarla al cliente.
        return peliculas.stream()
                .map(this::convertirA_DTO) // Llama al método de ayuda de abajo
                .collect(Collectors.toList());
    }

    @Override
    public PeliculaDTO crearPelicula(PeliculaDTO dto) {
        // 1. Convertir DTO a Entidad
        Pelicula nuevaPelicula = new Pelicula();
        nuevaPelicula.setTitulo(dto.getTitulo());
        nuevaPelicula.setSinopsis(dto.getSinopsis());
        nuevaPelicula.setClasificacion(dto.getClasificacion());
        nuevaPelicula.setDuracionMinutos(dto.getDuracionMinutos());
        nuevaPelicula.setRutaPoster(dto.getRutaPoster());
        nuevaPelicula.setEstado(dto.getEstado()); // Ej: "Cartelera"

        // 2. Guardar en BD
        Pelicula peliculaGuardada = peliculaRepository.save(nuevaPelicula);

        // 3. Convertir de vuelta a DTO y retornar
        return convertirA_DTO(peliculaGuardada);
    }

    @Override
    public PeliculaDTO actualizarPelicula(int id, PeliculaDTO dto) {
        Pelicula existente = peliculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Película no encontrada"));

        // Actualizamos los campos
        existente.setTitulo(dto.getTitulo());
        existente.setSinopsis(dto.getSinopsis());
        existente.setClasificacion(dto.getClasificacion());
        existente.setDuracionMinutos(dto.getDuracionMinutos());
        existente.setRutaPoster(dto.getRutaPoster());
        existente.setEstado(dto.getEstado()); // ¡Aquí se cambia el estado!

        Pelicula actualizada = peliculaRepository.save(existente);
        return convertirA_DTO(actualizada);
    }

    @Override
    public void eliminarPelicula(int id) {
        peliculaRepository.deleteById(id);
    }

    /**
     * Método de ayuda privado para convertir una Entidad a un DTO.
     */
    private PeliculaDTO convertirA_DTO(Pelicula pelicula) {
        return new PeliculaDTO(
                pelicula.getPeliculaID(),
                pelicula.getTitulo(),
                pelicula.getSinopsis(),
                pelicula.getClasificacion(),
                pelicula.getDuracionMinutos(),
                pelicula.getRutaPoster(),
                pelicula.getEstado()
        );
    }
}