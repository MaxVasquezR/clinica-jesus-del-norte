package pe.jesusdelnorte.citasync.security;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.repository.UsuarioRepository;

/**
 * Convierte el JWT en la sesión de Spring y comprueba que siga vigente: un token emitido antes de desactivar
 * al usuario, desactivar su rol o cambiarle el rol deja de servir (401).
 */
@Component
public class SesionActivaJwtConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    private final UsuarioRepository usuarioRepository;
    private final JwtAuthenticationConverter delegado = new JwtAuthenticationConverter();

    public SesionActivaJwtConverter(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
        JwtGrantedAuthoritiesConverter authorities = new JwtGrantedAuthoritiesConverter();
        authorities.setAuthoritiesClaimName(SecurityUtils.AUTHORITIES_CLAIM);
        authorities.setAuthorityPrefix("");
        delegado.setJwtGrantedAuthoritiesConverter(authorities);
    }

    @Override
    @Transactional(readOnly = true)
    public AbstractAuthenticationToken convert(Jwt jwt) {
        AbstractAuthenticationToken sesion = delegado.convert(jwt);
        boolean vigente = usuarioRepository
            .findOneWithToOneRelationshipsByUsername(jwt.getSubject())
            .filter(usuario -> usuario.getActivo() && usuario.getRol().getActivo())
            .map(usuario -> AuthoritiesConstants.PREFIJO_ROL + usuario.getRol().getNombre().name())
            .filter(rol ->
                sesion
                    .getAuthorities()
                    .stream()
                    .anyMatch(a -> rol.equals(a.getAuthority()))
            )
            .isPresent();
        if (!vigente) {
            throw new InvalidBearerTokenException("La sesión ya no es válida. Inicie sesión nuevamente.");
        }
        return sesion;
    }
}
