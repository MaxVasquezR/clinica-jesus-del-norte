package pe.jesusdelnorte.citasync.security;

/**
 * Constants for Spring Security authorities. Cada rol de la entidad Rol es la authority ROLE_ + nombre.
 */
public final class AuthoritiesConstants {

    public static final String ADMIN = "ROLE_ADMINISTRADOR";

    public static final String RECEPCIONISTA = "ROLE_RECEPCIONISTA";

    public static final String ENFERMERA = "ROLE_ENFERMERA";

    public static final String MEDICO = "ROLE_MEDICO";

    public static final String CAJERO = "ROLE_CAJERO";

    public static final String ANONYMOUS = "ROLE_ANONYMOUS";

    public static final String PREFIJO_ROL = "ROLE_";

    private AuthoritiesConstants() {}
}
