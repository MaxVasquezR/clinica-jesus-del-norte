package pe.jesusdelnorte.citasync.security.jwt;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Optional;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import pe.jesusdelnorte.citasync.domain.Rol;
import pe.jesusdelnorte.citasync.domain.Usuario;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoRol;
import pe.jesusdelnorte.citasync.repository.UsuarioRepository;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

/**
 * Las pruebas de JWT no levantan la base: el usuario de cualquier token es un Administrador activo.
 */
@TestConfiguration
public class SesionDePruebaConfiguration {

    @Bean
    public ObjectMapper objectMapper() {
        return JsonMapper.builder().build();
    }

    @Bean
    public UsuarioRepository usuarioRepository() {
        UsuarioRepository repositorio = mock(UsuarioRepository.class);
        when(repositorio.findOneWithToOneRelationshipsByUsername(anyString())).thenAnswer(invocacion ->
            Optional.of(
                new Usuario().username(invocacion.getArgument(0)).activo(true).rol(new Rol().nombre(TipoRol.ADMINISTRADOR).activo(true))
            )
        );
        return repositorio;
    }
}
