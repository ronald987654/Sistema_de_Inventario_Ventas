package episs.unaj.com.inventario.controller;

import episs.unaj.com.inventario.dto.VentaForm;
import episs.unaj.com.inventario.entity.Venta;
import episs.unaj.com.inventario.service.PersonaService;
import episs.unaj.com.inventario.service.ProductoService;
import episs.unaj.com.inventario.service.VentaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/ventas")
public class VentaController {

    private final VentaService ventaService;
    private final PersonaService personaService;
    private final ProductoService productoService;

    public VentaController(VentaService ventaService,
                           PersonaService personaService,
                           ProductoService productoService) {
        this.ventaService = ventaService;
        this.personaService = personaService;
        this.productoService = productoService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("ventas", ventaService.listar());
        return "ventas/index";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("ventaForm", new VentaForm());
        cargarFormulario(model);
        return "ventas/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute("ventaForm") VentaForm ventaForm,
                          BindingResult result,
                          Model model,
                          RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            cargarFormulario(model);
            return "ventas/form";
        }

        try {
            Venta venta = ventaService.guardar(ventaForm);
            redirectAttributes.addFlashAttribute("success", "Venta registrada correctamente");
            return "redirect:/ventas/ver/" + venta.getId();
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            cargarFormulario(model);
            return "ventas/form";
        }
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Venta venta = ventaService.buscarPorId(id).orElse(null);
        if (venta == null) {
            redirectAttributes.addFlashAttribute("error", "Venta no encontrada");
            return "redirect:/ventas";
        }
        model.addAttribute("venta", venta);
        return "ventas/ver";
    }

    @GetMapping("/boleta/{id}")
    public String boleta(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Venta venta = ventaService.buscarPorId(id).orElse(null);
        if (venta == null) {
            redirectAttributes.addFlashAttribute("error", "Venta no encontrada");
            return "redirect:/ventas";
        }
        model.addAttribute("venta", venta);
        return "ventas/boleta";
    }

    private void cargarFormulario(Model model) {
        model.addAttribute("personas", personaService.listar());
        model.addAttribute("productos", productoService.listarConStock());
    }
}
