package pe.jesusdelnorte.citasync.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The TipoDocumento enumeration. En JSON se escribe en PascalCase (EN_TRIAJE -> "EnTriaje");
 * en la base, con el nombre en MAYÚSCULAS.
 */
public enum TipoDocumento {
    @JsonProperty("DNI")
    DNI,

    @JsonProperty("CarnetExtranjeria")
    CARNET_EXTRANJERIA,

    @JsonProperty("Pasaporte")
    PASAPORTE,
}
