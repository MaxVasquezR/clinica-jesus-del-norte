package pe.jesusdelnorte.citasync.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The EstadoPago enumeration. En JSON se escribe en PascalCase (EN_TRIAJE -> "EnTriaje");
 * en la base, con el nombre en MAYÚSCULAS.
 */
public enum EstadoPago {
    @JsonProperty("Pagado")
    PAGADO,

    @JsonProperty("Anulado")
    ANULADO,

    @JsonProperty("Reembolsado")
    REEMBOLSADO,
}
