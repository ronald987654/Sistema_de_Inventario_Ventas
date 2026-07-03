package episs.unaj.com.inventario.service.impl;

import episs.unaj.com.inventario.dto.DetalleForm;
import episs.unaj.com.inventario.dto.VentaForm;
import episs.unaj.com.inventario.entity.DetalleVenta;
import episs.unaj.com.inventario.entity.Persona;
import episs.unaj.com.inventario.entity.Producto;
import episs.unaj.com.inventario.entity.Venta;
import episs.unaj.com.inventario.repository.PersonaRepository;
import episs.unaj.com.inventario.repository.ProductoRepository;
import episs.unaj.com.inventario.repository.VentaRepository;
import episs.unaj.com.inventario.service.VentaService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;
    private final PersonaRepository personaRepository;
    private final ProductoRepository productoRepository;

    public VentaServiceImpl(VentaRepository ventaRepository,
                            PersonaRepository personaRepository,
                            ProductoRepository productoRepository) {
        this.ventaRepository = ventaRepository;
        this.personaRepository = personaRepository;
        this.productoRepository = productoRepository;
    }

    @Override
    public List<Venta> listar() {
        return ventaRepository.findAllByOrderByFechaDesc();
    }

    @Override
    public Optional<Venta> buscarPorId(Long id) {
        return ventaRepository.findById(id);
    }

    @Override
    @Transactional
    public Venta guardar(VentaForm ventaForm) {
        Persona persona = personaRepository.findById(ventaForm.getPersonaId())
                .orElseThrow(() -> new IllegalArgumentException("La persona seleccionada no existe"));

        Venta venta = new Venta();
        venta.setFecha(LocalDateTime.now());
        venta.setPersona(persona);

        BigDecimal total = BigDecimal.ZERO;
        int detallesValidos = 0;

        for (DetalleForm item : ventaForm.getDetalles()) {
            if (item.getProductoId() == null || item.getCantidad() == null || item.getCantidad() <= 0) {
                continue;
            }

            Producto producto = productoRepository.findById(item.getProductoId())
                    .orElseThrow(() -> new IllegalArgumentException("Uno de los productos seleccionados no existe"));

            if (!producto.tieneStock(item.getCantidad())) {
                throw new IllegalArgumentException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            BigDecimal precioUnitario = producto.getPrecio();
            BigDecimal subtotal = precioUnitario.multiply(BigDecimal.valueOf(item.getCantidad()));

            DetalleVenta detalle = new DetalleVenta();
            detalle.setProducto(producto);
            detalle.setCantidad(item.getCantidad());
            detalle.setPrecioUnitario(precioUnitario);
            detalle.setSubtotal(subtotal);

            venta.agregarDetalle(detalle);
            producto.descontarStock(item.getCantidad());
            productoRepository.save(producto);

            total = total.add(subtotal);
            detallesValidos++;
        }

        if (detallesValidos == 0) {
            throw new IllegalArgumentException("Debe agregar al menos un producto con cantidad válida");
        }

        venta.setTotal(total);
        return ventaRepository.save(venta);
    }

    @Override
    public BigDecimal calcularTotalVendido() {
        return ventaRepository.findAll().stream()
                .map(Venta::getTotal)
                .filter(total -> total != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    @Override
    public long contarVentas() {
        return ventaRepository.count();
    }
}
