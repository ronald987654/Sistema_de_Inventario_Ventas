package episs.unaj.com.inventario.service.impl;

import episs.unaj.com.inventario.entity.Producto;
import episs.unaj.com.inventario.repository.DetalleVentaRepository;
import episs.unaj.com.inventario.repository.ProductoRepository;
import episs.unaj.com.inventario.service.ProductoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;
    private final DetalleVentaRepository detalleVentaRepository;

    public ProductoServiceImpl(ProductoRepository productoRepository,
                               DetalleVentaRepository detalleVentaRepository) {
        this.productoRepository = productoRepository;
        this.detalleVentaRepository = detalleVentaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Producto> listar() {
        return productoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Producto> listarConStock() {
        return productoRepository.findByStockGreaterThan(0);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Producto> listarStockBajo() {
        return productoRepository.findByStockLessThanEqual(5);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Producto> buscarPorId(Long id) {
        return productoRepository.findById(id);
    }

    @Override
    @Transactional
    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        if (detalleVentaRepository.existsByProductoId(id)) {
            throw new IllegalArgumentException(
                    "No se puede eliminar el producto \"" + producto.getNombre() + "\" porque ya está registrado en una venta."
            );
        }

        productoRepository.delete(producto);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean productoTieneVentas(Long productoId) {
        return detalleVentaRepository.existsByProductoId(productoId);
    }
}