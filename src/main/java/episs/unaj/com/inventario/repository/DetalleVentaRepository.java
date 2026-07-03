package episs.unaj.com.inventario.repository;

import episs.unaj.com.inventario.entity.DetalleVenta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {

    List<DetalleVenta> findByVentaId(Long ventaId);

    boolean existsByProductoId(Long productoId);
}