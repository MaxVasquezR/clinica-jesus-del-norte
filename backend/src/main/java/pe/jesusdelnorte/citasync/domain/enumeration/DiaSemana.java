package pe.jesusdelnorte.citasync.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The DiaSemana enumeration. En JSON se escribe en PascalCase (EN_TRIAJE -> "EnTriaje");
 * en la base, con el nombre en MAYÚSCULAS.
 */
public enum DiaSemana {
    @JsonProperty("Lunes")
    LUNES,

    @JsonProperty("Martes")
    MARTES,

    @JsonProperty("Miercoles")
    MIERCOLES,

    @JsonProperty("Jueves")
    JUEVES,

    @JsonProperty("Viernes")
    VIERNES,

    @JsonProperty("Sabado")
    SABADO,

    @JsonProperty("Domingo")
    DOMINGO,
}
