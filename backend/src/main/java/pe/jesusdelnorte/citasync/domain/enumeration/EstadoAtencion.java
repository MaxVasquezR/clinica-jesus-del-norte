package pe.jesusdelnorte.citasync.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The EstadoAtencion enumeration. En JSON se escribe en PascalCase (EN_TRIAJE -> "EnTriaje");
 * en la base, con el nombre en MAYÚSCULAS.
 */
public enum EstadoAtencion {
    @JsonProperty("EnCurso")
    EN_CURSO,

    @JsonProperty("Completada")
    COMPLETADA,

    @JsonProperty("Suspendida")
    SUSPENDIDA,
}
