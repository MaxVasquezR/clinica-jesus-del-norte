package pe.jesusdelnorte.citasync.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The TipoComprobante enumeration. En JSON se escribe en PascalCase (EN_TRIAJE -> "EnTriaje");
 * en la base, con el nombre en MAYÚSCULAS.
 */
public enum TipoComprobante {
    @JsonProperty("Boleta")
    BOLETA,

    @JsonProperty("Factura")
    FACTURA,
}
