package pe.jesusdelnorte.citasync.service.clinica.dto;

import com.fasterxml.jackson.annotation.JsonUnwrapped;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;
import tools.jackson.databind.annotation.JsonDeserialize;

public final class CitaDtos {

    private CitaDtos() {}

    public record CrearCitaDto(
        @NotNull(message = "Debe indicar un paciente válido.")
        @Min(value = 1, message = "Debe indicar un paciente válido.")
        Long pacienteId,
        @NotNull(message = "Debe indicar un médico válido.") @Min(value = 1, message = "Debe indicar un médico válido.") Long medicoId,
        @NotNull(message = "Debe indicar una especialidad válida.")
        @Min(value = 1, message = "Debe indicar una especialidad válida.")
        Long especialidadId,
        @NotNull(message = Mensajes.OBLIGATORIO) @JsonDeserialize(using = FechaHoraClinicaDeserializer.class) LocalDateTime fechaHoraCita,
        @Size(max = 500, message = Mensajes.LONGITUD_MAXIMA) String motivoConsulta
    ) {}

    /** Reprogramación o corrección del motivo. El estado cambia por PATCH /estado o por el flujo clínico. */
    public record ActualizarCitaDto(
        @JsonDeserialize(using = FechaHoraClinicaDeserializer.class) LocalDateTime fechaHoraCita,
        @Size(max = 500, message = Mensajes.LONGITUD_MAXIMA) String motivoConsulta
    ) {}

    public record CambiarEstadoCitaDto(
        @NotNull(message = Mensajes.OBLIGATORIO) EstadoCita estado,
        @Size(max = 500, message = Mensajes.LONGITUD_MAXIMA) String observacion
    ) {}

    public record CancelarCitaDto(
        @NotBlank(message = "La observación de cancelación es obligatoria.")
        @Size(min = 5, max = 500, message = Mensajes.LONGITUD_RANGO)
        String observacionCancelacion
    ) {}

    public record CitaResponseDto(
        Long id,
        String codigoCita,
        Long pacienteId,
        String pacienteNombre,
        Long medicoId,
        String medicoNombre,
        Long especialidadId,
        String especialidadNombre,
        LocalDateTime fechaHoraCita,
        String motivoConsulta,
        BigDecimal precioConsulta,
        EstadoCita estado,
        LocalDateTime fechaHoraLlegada,
        String observacionCancelacion,
        @JsonUnwrapped Auditoria auditoria
    ) {}

    public record HistorialCitaResponseDto(
        Long id,
        Long citaId,
        EstadoCita estadoAnterior,
        EstadoCita estadoNuevo,
        String observacion,
        @JsonUnwrapped Auditoria auditoria
    ) {}
}
