package pe.jesusdelnorte.citasync.web.rest.clinica;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoRol;

/**
 * Roles que pueden usar un endpoint. Lo aplica {@link FiltroRolInterceptor} antes de leer el cuerpo:
 * sin sesión responde 401 y con otro rol, 403 con los roles permitidos.
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE, ElementType.METHOD })
public @interface RolPermitido {
    TipoRol[] value();
}
