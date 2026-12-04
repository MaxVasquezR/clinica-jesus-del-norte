package pe.jesusdelnorte.citasync.service.clinica.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import pe.jesusdelnorte.citasync.service.clinica.dto.PersonaDtos.ActualizarPersonaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PersonaDtos.DatosPersonaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PersonaDtos.PersonaResponseDto;

public final class PacienteDtos {

    private static final String POLIZA_OBLIGATORIA = "El número de póliza es obligatorio si el paciente tiene aseguradora.";

    private PacienteDtos() {}

    public record CrearPacienteDto(
        @NotNull(message = Mensajes.OBLIGATORIO) @Valid DatosPersonaDto persona,
        @Min(value = 1, message = "Debe indicar una aseguradora válida.") Long aseguradoraId,
        @Size(max = 40, message = Mensajes.LONGITUD_MAXIMA) String numeroPoliza,
        @Size(max = 500, message = Mensajes.LONGITUD_MAXIMA) String alergias,
        Boolean activo
    ) {
        public CrearPacienteDto {
            activo = activo == null || activo;
        }

        @JsonIgnore
        @AssertTrue(message = POLIZA_OBLIGATORIA)
        public boolean isPolizaIndicada() {
            return aseguradoraId == null || (numeroPoliza != null && !numeroPoliza.isBlank());
        }
    }

    public record ActualizarPacienteDto(
        @NotNull(message = Mensajes.OBLIGATORIO) @Valid ActualizarPersonaDto persona,
        @Min(value = 1, message = "Debe indicar una aseguradora válida.") Long aseguradoraId,
        @Size(max = 40, message = Mensajes.LONGITUD_MAXIMA) String numeroPoliza,
        @Size(max = 500, message = Mensajes.LONGITUD_MAXIMA) String alergias,
        Boolean activo
    ) {
        public ActualizarPacienteDto {
            activo = activo == null || activo;
        }

        @JsonIgnore
        @AssertTrue(message = POLIZA_OBLIGATORIA)
        public boolean isPolizaIndicada() {
            return aseguradoraId == null || (numeroPoliza != null && !numeroPoliza.isBlank());
        }
    }

    public record PacienteResponseDto(
        Long id,
        String codigoPaciente,
        Long aseguradoraId,
        String aseguradoraNombre,
        String numeroPoliza,
        String alergias,
        boolean activo,
        PersonaResponseDto persona,
        @JsonUnwrapped Auditoria auditoria
    ) {}
}
