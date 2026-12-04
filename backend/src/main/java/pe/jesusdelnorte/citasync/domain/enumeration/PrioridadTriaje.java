package pe.jesusdelnorte.citasync.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The PrioridadTriaje enumeration. En JSON se escribe en PascalCase (EN_TRIAJE -> "EnTriaje");
 * en la base, con el nombre en MAYÚSCULAS.
 */
public enum PrioridadTriaje {
    @JsonProperty("Baja")
    BAJA,

    @JsonProperty("Media")
    MEDIA,

    @JsonProperty("Alta")
    ALTA,

    @JsonProperty("Critica")
    CRITICA,
}
