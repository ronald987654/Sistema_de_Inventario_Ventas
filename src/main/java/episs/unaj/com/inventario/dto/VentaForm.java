package episs.unaj.com.inventario.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.ArrayList;
import java.util.List;

public class VentaForm {

    @NotNull(message = "Debe seleccionar una persona")
    private Long personaId;

    @Valid
    private List<DetalleForm> detalles = new ArrayList<>();

    public VentaForm() {
        for (int i = 0; i < 5; i++) {
            detalles.add(new DetalleForm());
        }
    }

    public Long getPersonaId() {
        return personaId;
    }

    public void setPersonaId(Long personaId) {
        this.personaId = personaId;
    }

    public List<DetalleForm> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleForm> detalles) {
        this.detalles = detalles;
    }
}
