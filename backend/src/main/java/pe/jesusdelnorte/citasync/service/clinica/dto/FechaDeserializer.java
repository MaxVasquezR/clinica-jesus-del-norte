package pe.jesusdelnorte.citasync.service.clinica.dto;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;

/**
 * Lee una fecha sin hora. Acepta 1990-05-01 y también 1990-05-01T00:00:00, que es como la envía la interfaz.
 */
public class FechaDeserializer extends ValueDeserializer<LocalDate> {

    @Override
    public LocalDate deserialize(JsonParser parser, DeserializationContext contexto) {
        String texto = parser.getValueAsString();
        if (texto == null || texto.isBlank()) {
            return null;
        }
        try {
            return LocalDate.parse(texto.length() > 10 ? texto.substring(0, 10) : texto);
        } catch (DateTimeParseException e) {
            throw contexto.weirdStringException(texto, LocalDate.class, "no es una fecha válida");
        }
    }
}
