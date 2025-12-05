package mx.edu.utez.ExamenU3.controller;


import mx.edu.utez.ExamenU3.service.ProductoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }


    @PostMapping
    public ResponseEntity<mx.edu.utez.examenU3.model.Producto> create(@Valid @RequestBody ProductoDTO dto) {
        Producto producto = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(producto);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Producto> getById(@PathVariable Integer id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> update(@PathVariable Integer id,
                                           @Valid @RequestBody ProductoDTO dto) {
        Producto producto = service.update(id, dto);
        return ResponseEntity.ok(producto);
    }
}
