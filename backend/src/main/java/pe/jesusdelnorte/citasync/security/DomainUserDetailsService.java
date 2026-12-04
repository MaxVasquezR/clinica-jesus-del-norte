package pe.jesusdelnorte.citasync.security;

import java.util.List;
import java.util.Locale;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Usuario;
import pe.jesusdelnorte.citasync.repository.UsuarioRepository;

/**
 * Autentica contra la tabla usuario (entidades Usuario y Rol del JDL). Lo usa POST /api/authenticate de JHipster;
 * POST /api/auth/login agrega el bloqueo por intentos y el refresh token.
 */
@Component("userDetailsService")
public class DomainUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public DomainUserDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) {
        return usuarioRepository
            .findOneWithToOneRelationshipsByUsername(username.trim().toLowerCase(Locale.ROOT))
            .map(DomainUserDetailsService::crearUsuarioSpring)
            .orElseThrow(() -> new UsernameNotFoundException("Usuario o contraseña incorrectos."));
    }

    private static User crearUsuarioSpring(Usuario usuario) {
        return new User(
            usuario.getUsername(),
            usuario.getContrasenaHash(),
            usuario.getActivo() && usuario.getRol().getActivo(),
            true,
            true,
            true,
            List.of(new SimpleGrantedAuthority(AuthoritiesConstants.PREFIJO_ROL + usuario.getRol().getNombre().name()))
        );
    }
}
