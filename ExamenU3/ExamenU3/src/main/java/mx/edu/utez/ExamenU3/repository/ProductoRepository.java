package mx.edu.utez.ExamenU3.repository;




import mx.edu.utez.ExamenU3.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    boolean existsBySku(String sku);
}
