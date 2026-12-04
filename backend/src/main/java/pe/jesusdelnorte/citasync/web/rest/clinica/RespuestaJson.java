package pe.jesusdelnorte.citasync.web.rest.clinica;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

/**
 * Escribe un ApiResponse de error fuera de un controlador: en los filtros de seguridad y en {@link FiltroRolInterceptor}.
 */
@Component
public class RespuestaJson {

    private final ObjectMapper objectMapper;

    public RespuestaJson(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public void escribir(HttpServletResponse response, HttpStatus status, String mensaje) throws IOException {
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.getWriter().write(objectMapper.writeValueAsString(ApiResponse.fallo(mensaje)));
    }
}
