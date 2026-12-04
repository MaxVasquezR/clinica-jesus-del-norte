package pe.jesusdelnorte.citasync.domain.enumeration;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * The Sexo enumeration. En JSON se escribe en PascalCase (EN_TRIAJE -> "EnTriaje");
 * en la base, con el nombre en MAYÚSCULAS.
 */
public enum Sexo {
    @JsonProperty("Femenino")
    FEMENINO,

    @JsonProperty("Masculino")
    MASCULINO,
}
