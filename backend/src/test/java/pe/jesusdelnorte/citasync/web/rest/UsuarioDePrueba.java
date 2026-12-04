package pe.jesusdelnorte.citasync.web.rest;

import jakarta.persistence.EntityManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import pe.jesusdelnorte.citasync.domain.Persona;
import pe.jesusdelnorte.citasync.domain.Rol;
import pe.jesusdelnorte.citasync.domain.Usuario;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoDocumento;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoRol;

/**
 * Crea en la base de la prueba un usuario de la tabla usuario (con su persona y su rol), porque el inicio de
 * sesión y la validación del JWT lo buscan ahí. Las pruebas que lo usan son @Transactional: se descarta al terminar.
 */
public final class UsuarioDePrueba {

    private UsuarioDePrueba() {}

    public static Usuario crear(EntityManager em, PasswordEncoder passwordEncoder, String username, String clave, TipoRol tipoRol) {
        Persona persona = new Persona()
            .tipoDocumento(TipoDocumento.DNI)
            .numeroDocumento("99" + Math.abs(username.hashCode() % 1000000))
            .nombres("Usuario")
            .apellidos("De Prueba");
        em.persist(persona);
        Rol rol = new Rol().nombre(tipoRol).activo(true);
        em.persist(rol);
        Usuario usuario = new Usuario()
            .username(username)
            .contrasenaHash(passwordEncoder.encode(clave))
            .activo(true)
            .intentosFallidos(0)
            .persona(persona)
            .rol(rol);
        em.persist(usuario);
        em.flush();
        return usuario;
    }
}
