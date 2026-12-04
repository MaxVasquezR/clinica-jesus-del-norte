package pe.jesusdelnorte.citasync.service.clinica.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.LocalDateTime;
import pe.jesusdelnorte.citasync.domain.EntidadAuditable;
import pe.jesusdelnorte.citasync.service.clinica.Horas;

/**
 * Campos de auditoría que devuelven todas las respuestas, en hora de Lima. Se incluyen con @JsonUnwrapped,
 * así quedan al mismo nivel que los demás campos del registro.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record Auditoria(
    LocalDateTime fechaCreacion,
    String usuarioCreacion,
    LocalDateTime fechaActualizacion,
    String usuarioActualizacion
) {
    public static Auditoria de(EntidadAuditable entidad) {
        return new Auditoria(
            Horas.local(entidad.getFechaCreacion()),
            entidad.getUsuarioCreacion(),
            Horas.local(entidad.getFechaActualizacion()),
            entidad.getUsuarioActualizacion()
        );
    }
}
