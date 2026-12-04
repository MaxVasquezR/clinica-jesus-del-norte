package pe.jesusdelnorte.citasync.web.rest.clinica;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.stream.Collectors;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import pe.jesusdelnorte.citasync.security.AuthoritiesConstants;
import pe.jesusdelnorte.citasync.security.SecurityUtils;
import pe.jesusdelnorte.citasync.service.clinica.Enumeraciones;

/**
 * Filtro de autorización por rol de la API de la clínica (anotación {@link RolPermitido}).
 * Responde con el mismo ApiResponse que el resto de la API y dice qué roles pueden hacer la operación.
 */
@Component
public class FiltroRolInterceptor implements HandlerInterceptor {

    static final String SIN_SESION = "Debe iniciar sesión: envíe el token en la cabecera Authorization: Bearer {token}.";

    private final RespuestaJson respuestaJson;

    public FiltroRolInterceptor(RespuestaJson respuestaJson) {
        this.respuestaJson = respuestaJson;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws IOException {
        if (!(handler instanceof HandlerMethod metodo)) {
            return true;
        }
        RolPermitido permitido = metodo.getMethodAnnotation(RolPermitido.class);
        if (permitido == null) {
            permitido = metodo.getBeanType().getAnnotation(RolPermitido.class);
        }
        if (permitido == null) {
            return true;
        }

        if (!SecurityUtils.isAuthenticated()) {
            respuestaJson.escribir(response, HttpStatus.UNAUTHORIZED, SIN_SESION);
            return false;
        }
        String[] authorities = Arrays.stream(permitido.value())
            .map(rol -> AuthoritiesConstants.PREFIJO_ROL + rol.name())
            .toArray(String[]::new);
        if (!SecurityUtils.hasCurrentUserAnyOfAuthorities(authorities)) {
            String roles = Arrays.stream(permitido.value()).map(Enumeraciones::nombre).collect(Collectors.joining(", "));
            respuestaJson.escribir(
                response,
                HttpStatus.FORBIDDEN,
                "Su rol no tiene permiso para esta operación. Roles permitidos: " + roles + "."
            );
            return false;
        }
        return true;
    }
}
