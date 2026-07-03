package episs.unaj.com.inventario.service;

import episs.unaj.com.inventario.entity.Persona;

import java.util.List;
import java.util.Optional;

public interface PersonaService {

    List<Persona> listar();

    Optional<Persona> buscarPorId(Long id);

    Persona guardar(Persona persona);

    void eliminar(Long id);

    boolean personaTieneVentas(Long personaId);
}