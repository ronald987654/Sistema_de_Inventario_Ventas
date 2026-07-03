package episs.unaj.com.inventario.controller;

import episs.unaj.com.inventario.service.ProductoService;
import episs.unaj.com.inventario.service.VentaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/reportes")
public class ReporteController {

    private final VentaService ventaService;
    private final ProductoService productoService;

    public ReporteController(VentaService ventaService, ProductoService productoService) {
        this.ventaService = ventaService;
        this.productoService = productoService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("totalVendido", ventaService.calcularTotalVendido());
        model.addAttribute("cantidadVentas", ventaService.contarVentas());
        model.addAttribute("productosStockBajo", productoService.listarStockBajo());
        return "reportes/index";
    }
}
