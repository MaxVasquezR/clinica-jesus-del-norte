package pe.jesusdelnorte.citasync.service.clinica.dto;

import com.fasterxml.jackson.annotation.JsonUnwrapped;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;
import pe.jesusdelnorte.citasync.domain.enumeration.Sexo;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoDocumento;
import tools.jackson.databind.annotation.JsonDeserialize;

/**
 * Datos de una persona. Una persona se registra una sola vez por documento y se reutiliza como paciente,
 * médico o usuario.
 */
public final class PersonaDtos {

    private static final String PATRON_TELEFONO = "^(\\+?[0-9]{7,15})?$";

    private PersonaDtos() {}

    /** Datos de persona que se pueden corregir. El documento no cambia después del registro. */
    public interface DatosEditables {
        String nombres();

        String apellidos();

        LocalDate fechaNacimiento();

        Sexo sexo();

        String telefono();

        String email();

        String direccion();
    }

    public record ActualizarPersonaDto(
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(min = 2, max = 100, message = Mensajes.LONGITUD_RANGO) String nombres,
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(min = 2, max = 100, message = Mensajes.LONGITUD_RANGO) String apellidos,
        @JsonDeserialize(using = FechaDeserializer.class) LocalDate fechaNacimiento,
        Sexo sexo,
        @Size(max = 20, message = Mensajes.LONGITUD_MAXIMA) @Pattern(regexp = PATRON_TELEFONO, message = Mensajes.TELEFONO) String telefono,
        @Email(message = Mensajes.CORREO) @Size(max = 120, message = Mensajes.LONGITUD_MAXIMA) String email,
        @Size(max = 200, message = Mensajes.LONGITUD_MAXIMA) String direccion
    ) implements DatosEditables {}

    /** Datos de persona para un registro nuevo. Si el documento ya existe, se reutiliza esa persona. */
    public record DatosPersonaDto(
        @NotNull(message = "El tipo de documento es obligatorio.") TipoDocumento tipoDocumento,
        @NotBlank(message = "El número de documento es obligatorio.")
        @Size(min = 5, max = 15, message = "El número de documento debe tener entre 5 y 15 caracteres.")
        String numeroDocumento,
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(min = 2, max = 100, message = Mensajes.LONGITUD_RANGO) String nombres,
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(min = 2, max = 100, message = Mensajes.LONGITUD_RANGO) String apellidos,
        @JsonDeserialize(using = FechaDeserializer.class) LocalDate fechaNacimiento,
        Sexo sexo,
        @Size(max = 20, message = Mensajes.LONGITUD_MAXIMA) @Pattern(regexp = PATRON_TELEFONO, message = Mensajes.TELEFONO) String telefono,
        @Email(message = Mensajes.CORREO) @Size(max = 120, message = Mensajes.LONGITUD_MAXIMA) String email,
        @Size(max = 200, message = Mensajes.LONGITUD_MAXIMA) String direccion
    ) implements DatosEditables {}

    public record PersonaResponseDto(
        Long id,
        TipoDocumento tipoDocumento,
        String numeroDocumento,
        String nombres,
        String apellidos,
        String nombreCompleto,
        LocalDateTime fechaNacimiento,
        Sexo sexo,
        String telefono,
        String email,
        String direccion,
        @JsonUnwrapped Auditoria auditoria
    ) {}
}
