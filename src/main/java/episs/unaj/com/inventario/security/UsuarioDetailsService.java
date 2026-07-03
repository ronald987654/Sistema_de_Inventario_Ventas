package episs.unaj.com.inventario.security;

import episs.unaj.com.inventario.entity.Usuario;
import episs.unaj.com.inventario.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UsuarioDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        String rol = usuario.getRol() == null ? "ADMIN" : usuario.getRol().replace("ROLE_", "");

        return User.withUsername(usuario.getUsername())
                .password(usuario.getPassword())
                .roles(rol)
                .disabled(Boolean.FALSE.equals(usuario.getActivo()))
                .build();
    }
}
