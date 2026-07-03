package episs.unaj.com.inventario.service;

import episs.unaj.com.inventario.dto.VentaForm;
import episs.unaj.com.inventario.entity.Venta;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface VentaService {

    List<Venta> listar();

    Optional<Venta> buscarPorId(Long id);

    Venta guardar(VentaForm ventaForm);

    BigDecimal calcularTotalVendido();

    long contarVentas();
}