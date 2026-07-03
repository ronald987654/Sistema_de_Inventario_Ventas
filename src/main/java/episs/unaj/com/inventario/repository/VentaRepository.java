package episs.unaj.com.inventario.repository;

import episs.unaj.com.inventario.entity.Venta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.List;

public interface VentaRepository extends JpaRepository<Venta, Long> {

    List<Venta> findAllByOrderByFechaDesc();

    boolean existsByPersonaId(Long personaId);

    @Query("SELECT COALESCE(SUM(v.total), 0) FROM Venta v")
    BigDecimal calcularTotalVendido();
}