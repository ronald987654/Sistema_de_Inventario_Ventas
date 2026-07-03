package episs.unaj.com.inventario.service;

import episs.unaj.com.inventario.entity.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoService {

    List<Producto> listar();

    List<Producto> listarConStock();

    List<Producto> listarStockBajo();

    Optional<Producto> buscarPorId(Long id);

    Producto guardar(Producto producto);

    void eliminar(Long id);

    boolean productoTieneVentas(Long productoId);
}