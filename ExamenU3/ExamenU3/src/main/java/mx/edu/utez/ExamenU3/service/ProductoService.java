package mx.edu.utez.ExamenU3.service;



import mx.edu.utez.ExamenU3.repository.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    // 1. POST - Crear producto
    public mx.edu.utez.examenU3.model.Producto create(mx.edu.utez.examenU3.dto.ProductoDTO dto) {

        // Validaciones de negocio
        if (dto.getPrecio() <= 0.0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El precio debe ser mayor a 0.0"
            );
        }

        if (dto.getStock() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El stock no puede ser negativo"
            );
        }

        // Validación de unicidad de SKU
        if (repository.existsBySku(dto.getSku())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Ya existe un producto con el SKU: " + dto.getSku()
            );
        }

        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setPrecio(dto.getPrecio());
        producto.setSku(dto.getSku());      // solo se asigna aquí
        producto.setStock(dto.getStock());

        return repository.save(producto);
    }

    // 2. GET - Buscar por id
    public Producto getById(Integer id) {
        Optional<Producto> optional = repository.findById(id);
        if (optional.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No se encontró el producto con id " + id
            );
        }
        return optional.get();
    }

    // 3. PUT - Actualizar producto (nombre, precio, stock; SKU NO se toca)
    public Producto update(Integer id, ProductoDTO dto) {
        Optional<Producto> optional = repository.findById(id);
        if (optional.isEmpty()) {
            // Validar que el id exista
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El id del producto no existe"
            );
        }

        if (dto.getPrecio() <= 0.0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El precio debe ser mayor a 0.0"
            );
        }

        if (dto.getStock() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "El stock no puede ser negativo"
            );
        }

        Producto producto = optional.get();

        producto.setNombre(dto.getNombre());
        producto.setPrecio(dto.getPrecio());
        producto.setStock(dto.getStock());


        return repository.save(producto);
    }
}
