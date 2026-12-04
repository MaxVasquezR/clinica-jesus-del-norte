package pe.jesusdelnorte.citasync.service.clinica.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.format.DateTimeParseException;
import pe.jesusdelnorte.citasync.service.clinica.Horas;
import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;

/**
 * Lee una fecha y hora en la hora local de la clínica. Una fecha con Z u offset se convierte a Lima;
 * una sin zona se toma como hora de Lima. Así el horario del médico y los cruces comparan lo mismo.
 */
public class FechaHoraClinicaDeserializer extends ValueDeserializer<LocalDateTime> {

    @Override
    public LocalDateTime deserialize(JsonParser parser, DeserializationContext contexto) {
        String texto = parser.getValueAsString();
        if (texto == null || texto.isBlank()) {
            return null;
        }
        try {
            return OffsetDateTime.parse(texto).atZoneSameInstant(Horas.ZONA).toLocalDateTime();
        } catch (DateTimeParseException conZona) {
            try {
                return LocalDateTime.parse(texto);
            } catch (DateTimeParseException sinZona) {
                try {
                    return LocalDate.parse(texto).atStartOfDay();
                } catch (DateTimeParseException soloFecha) {
                    throw contexto.weirdStringException(texto, LocalDateTime.class, "no es una fecha y hora válida");
                }
            }
        }
    }
}
