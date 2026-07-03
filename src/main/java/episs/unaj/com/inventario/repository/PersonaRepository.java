package episs.unaj.com.inventario.repository;

import episs.unaj.com.inventario.entity.Persona;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonaRepository extends JpaRepository<Persona, Long> {
}
