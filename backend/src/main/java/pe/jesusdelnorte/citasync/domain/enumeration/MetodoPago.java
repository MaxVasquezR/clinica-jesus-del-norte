package pe.jesusdelnorte.citasync.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The MetodoPago enumeration. En JSON se escribe en PascalCase (EN_TRIAJE -> "EnTriaje");
 * en la base, con el nombre en MAYÚSCULAS.
 */
public enum MetodoPago {
    @JsonProperty("Yape")
    YAPE,

    @JsonProperty("Plin")
    PLIN,

    @JsonProperty("Tarjeta")
    TARJETA,

    @JsonProperty("Efectivo")
    EFECTIVO,
}
