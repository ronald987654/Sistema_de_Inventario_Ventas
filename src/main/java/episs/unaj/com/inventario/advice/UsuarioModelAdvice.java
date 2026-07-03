package episs.unaj.com.inventario.advice;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class UsuarioModelAdvice {

    @ModelAttribute("usuarioActual")
    public String usuarioActual(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return null;
        }

        return authentication.getName();
    }

    @ModelAttribute("esAdmin")
    public boolean esAdmin(Authentication authentication) {
        return tieneRol(authentication, "ROLE_ADMIN");
    }

    @ModelAttribute("esVendedor")
    public boolean esVendedor(Authentication authentication) {
        return tieneRol(authentication, "ROLE_VENDEDOR");
    }

    private boolean tieneRol(Authentication authentication, String rol) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return false;
        }

        return authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .anyMatch(rol::equals);
    }
}