package episs.unaj.com.inventario.service.impl;

import episs.unaj.com.inventario.entity.Persona;
import episs.unaj.com.inventario.repository.PersonaRepository;
import episs.unaj.com.inventario.repository.VentaRepository;
import episs.unaj.com.inventario.service.PersonaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PersonaServiceImpl implements PersonaService {

    private final PersonaRepository personaRepository;
    private final VentaRepository ventaRepository;

    public PersonaServiceImpl(PersonaRepository personaRepository,
                              VentaRepository ventaRepository) {
        this.personaRepository = personaRepository;
        this.ventaRepository = ventaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Persona> listar() {
        return personaRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Persona> buscarPorId(Long id) {
        return personaRepository.findById(id);
    }

    @Override
    @Transactional
    public Persona guardar(Persona persona) {
        return personaRepository.save(persona);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Persona persona = personaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado."));

        if (ventaRepository.existsByPersonaId(id)) {
            throw new IllegalArgumentException(
                    "No se puede eliminar el cliente \"" + persona.getNombreCompleto() + "\" porque ya tiene ventas registradas."
            );
        }

        personaRepository.delete(persona);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean personaTieneVentas(Long personaId) {
        return ventaRepository.existsByPersonaId(personaId);
    }
}