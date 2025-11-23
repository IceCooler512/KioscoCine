package com.tucine.kiosco.service;

import com.tucine.kiosco.dto.GolosinaDTO;
import com.tucine.kiosco.model.ProductoGolosina;
import com.tucine.kiosco.repository.ProductoGolosinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GolosinaServiceImpl implements GolosinaService {

    @Autowired
    private ProductoGolosinaRepository productoGolosinaRepository;

    @Override
    public List<GolosinaDTO> getGolosinas() {
        // 1. Llama al repositorio (findAll() es un método heredado de JpaRepository)
        List<ProductoGolosina> productos = productoGolosinaRepository.findAll();

        // 2. Mapea la lista de Entidades a DTOs
        return productos.stream()
                .map(this::convertirA_DTO)
                .collect(Collectors.toList());
    }

    @Override
    public GolosinaDTO crearGolosina(GolosinaDTO dto) {
        ProductoGolosina nuevo = new ProductoGolosina();
        nuevo.setNombre(dto.getNombre());
        nuevo.setPrecio(dto.getPrecio()); // BigDecimal
        nuevo.setTipo(dto.getTipo());
        nuevo.setRutaImagen(dto.getRutaImagen());
        // En crearGolosina:
        nuevo.setStock(dto.getStock());

        ProductoGolosina guardado = productoGolosinaRepository.save(nuevo);

        return convertirA_DTO(guardado);
    }

    /**
     * Método de ayuda privado para convertir una Entidad a un DTO.
     */
    private GolosinaDTO convertirA_DTO(ProductoGolosina p) {
        return new GolosinaDTO(
                p.getProductoID(),
                p.getNombre(),
                p.getPrecio(),
                p.getTipo(),
                p.getRutaImagen(),
                p.getStock() // <-- Pasar el stock
        );
    }

    @Override
    public GolosinaDTO agregarStock(int id, int cantidad) {
        ProductoGolosina producto = productoGolosinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        // Lógica de negocio: Sumar stock
        int nuevoStock = producto.getStock() + cantidad;
        producto.setStock(nuevoStock);

        ProductoGolosina guardado = productoGolosinaRepository.save(producto);
        return convertirA_DTO(guardado);
    }
}