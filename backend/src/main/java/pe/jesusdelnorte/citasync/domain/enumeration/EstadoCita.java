package pe.jesusdelnorte.citasync.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The EstadoCita enumeration. En JSON se escribe en PascalCase (EN_TRIAJE -> "EnTriaje");
 * en la base, con el nombre en MAYÚSCULAS.
 */
public enum EstadoCita {
    @JsonProperty("Solicitada")
    SOLICITADA,

    @JsonProperty("Confirmada")
    CONFIRMADA,

    @JsonProperty("EnTriaje")
    EN_TRIAJE,

    @JsonProperty("EnAtencion")
    EN_ATENCION,

    @JsonProperty("Finalizada")
    FINALIZADA,

    @JsonProperty("Cancelada")
    CANCELADA,

    @JsonProperty("NoAsistio")
    NO_ASISTIO,
}
