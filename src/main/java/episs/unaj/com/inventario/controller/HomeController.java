package episs.unaj.com.inventario.controller;

import episs.unaj.com.inventario.service.CategoriaService;
import episs.unaj.com.inventario.service.PersonaService;
import episs.unaj.com.inventario.service.ProductoService;
import episs.unaj.com.inventario.service.VentaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final CategoriaService categoriaService;
    private final PersonaService personaService;
    private final ProductoService productoService;
    private final VentaService ventaService;

    public HomeController(CategoriaService categoriaService,
                          PersonaService personaService,
                          ProductoService productoService,
                          VentaService ventaService) {
        this.categoriaService = categoriaService;
        this.personaService = personaService;
        this.productoService = productoService;
        this.ventaService = ventaService;
    }

    @GetMapping({"/", "/home"})
    public String home(Model model) {
        model.addAttribute("cantidadCategorias", categoriaService.listar().size());
        model.addAttribute("cantidadPersonas", personaService.listar().size());
        model.addAttribute("cantidadProductos", productoService.listar().size());
        model.addAttribute("cantidadVentas", ventaService.contarVentas());
        model.addAttribute("totalVendido", ventaService.calcularTotalVendido());
        return "home";
    }
}