package episs.unaj.com.inventario.controller;

import episs.unaj.com.inventario.entity.Persona;
import episs.unaj.com.inventario.service.PersonaService;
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
@RequestMapping("/personas")
public class PersonaController {

    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @GetMapping
    public String index(Model model) {
        model.addAttribute("personas", personaService.listar());
        return "personas/index";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("persona", new Persona());
        model.addAttribute("titulo", "Nuevo cliente");
        return "personas/form";
    }

    @PostMapping("/guardar")
    public String guardar(@Valid @ModelAttribute Persona persona,
                          BindingResult result,
                          Model model,
                          RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            model.addAttribute("titulo", persona.getId() == null ? "Nuevo cliente" : "Editar cliente");
            return "personas/form";
        }

        personaService.guardar(persona);
        redirectAttributes.addFlashAttribute("success", "Cliente guardado correctamente.");

        return "redirect:/personas";
    }

    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id,
                      Model model,
                      RedirectAttributes redirectAttributes) {

        Persona persona = personaService.buscarPorId(id).orElse(null);

        if (persona == null) {
            redirectAttributes.addFlashAttribute("error", "Cliente no encontrado.");
            return "redirect:/personas";
        }

        model.addAttribute("persona", persona);
        return "personas/ver";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id,
                         Model model,
                         RedirectAttributes redirectAttributes) {

        Persona persona = personaService.buscarPorId(id).orElse(null);

        if (persona == null) {
            redirectAttributes.addFlashAttribute("error", "Cliente no encontrado.");
            return "redirect:/personas";
        }

        model.addAttribute("persona", persona);
        model.addAttribute("titulo", "Editar cliente");

        return "personas/form";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id,
                           RedirectAttributes redirectAttributes) {

        try {
            personaService.eliminar(id);
            redirectAttributes.addFlashAttribute("success", "Cliente eliminado correctamente.");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/personas";
    }
}