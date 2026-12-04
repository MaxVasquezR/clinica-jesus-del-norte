package pe.jesusdelnorte.citasync.domain;

import java.time.Instant;

/**
 * Los cuatro campos de auditoría que tiene toda entidad del JDL. Los llena Spring Data JPA
 * (AuditingEntityListener) con el usuario de la sesión, o SISTEMA si no hay sesión.
 */
public interface EntidadAuditable {
    Instant getFechaCreacion();

    String getUsuarioCreacion();

    Instant getFechaActualizacion();

    String getUsuarioActualizacion();
}
