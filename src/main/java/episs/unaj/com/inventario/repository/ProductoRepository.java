package episs.unaj.com.inventario.repository;

import episs.unaj.com.inventario.entity.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    List<Producto> findByStockGreaterThan(Integer stock);

    List<Producto> findByStockLessThanEqual(Integer stock);
}