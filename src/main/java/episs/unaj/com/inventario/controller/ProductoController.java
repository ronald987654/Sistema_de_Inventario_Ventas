package episs.unaj.com.inventario.controller;

import episs.unaj.com.inventario.entity.Categoria;
import episs.unaj.com.inventario.entity.Producto;
import episs.unaj.com.inventario.service.CategoriaService;
import episs.unaj.com.inventario.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    public ProductoController(ProductoService productoService, CategoriaService categoriaService) {
        this.productoService = productoService;
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("productos", productoService.listar());
        return "productos/index";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categoriaId", null);
        cargarFormulario(model, "Nuevo producto");
        return "productos/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Producto producto,
                          BindingResult result,
                          @RequestParam(required = false) Long categoriaId,
                          Model model,
                          RedirectAttributes redirectAttributes) {
        if (categoriaId != null) {
            Categoria categoria = categoriaService.buscarPorId(categoriaId).orElse(null);
            producto.setCategoria(categoria);
        } else {
            producto.setCategoria(null);
        }

        if (result.hasErrors()) {
            model.addAttribute("categoriaId", categoriaId);
            cargarFormulario(model, producto.getId() == null ? "Nuevo producto" : "Editar producto");
            return "productos/form";
        }

        productoService.guardar(producto);
        redirectAttributes.addFlashAttribute("success", "Producto guardado correctamente");
        return "redirect:/productos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Producto producto = productoService.buscarPorId(id).orElse(null);
        if (producto == null) {
            redirectAttributes.addFlashAttribute("error", "Producto no encontrado");
            return "redirect:/productos";
        }
        model.addAttribute("producto", producto);
        model.addAttribute("categoriaId", producto.getCategoria() != null ? producto.getCategoria().getId() : null);
        cargarFormulario(model, "Editar producto");
        return "productos/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            productoService.eliminar(id);
            redirectAttributes.addFlashAttribute("success", "Producto eliminado correctamente");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/productos";
    }
    private void cargarFormulario(Model model, String titulo) {
        model.addAttribute("titulo", titulo);
        model.addAttribute("categorias", categoriaService.listar());
    }
}
