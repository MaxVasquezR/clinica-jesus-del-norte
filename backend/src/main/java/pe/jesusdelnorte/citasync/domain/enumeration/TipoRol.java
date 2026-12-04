package pe.jesusdelnorte.citasync.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The TipoRol enumeration. En JSON se escribe en PascalCase (EN_TRIAJE -> "EnTriaje");
 * en la base, con el nombre en MAYÚSCULAS.
 */
public enum TipoRol {
    @JsonProperty("Administrador")
    ADMINISTRADOR,

    @JsonProperty("Recepcionista")
    RECEPCIONISTA,

    @JsonProperty("Enfermera")
    ENFERMERA,

    @JsonProperty("Medico")
    MEDICO,

    @JsonProperty("Cajero")
    CAJERO,
}
