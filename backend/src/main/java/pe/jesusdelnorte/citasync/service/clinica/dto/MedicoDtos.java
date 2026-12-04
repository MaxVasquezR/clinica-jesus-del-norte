package pe.jesusdelnorte.citasync.service.clinica.dto;

import com.fasterxml.jackson.annotation.JsonUnwrapped;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.util.List;
import pe.jesusdelnorte.citasync.domain.enumeration.DiaSemana;
import pe.jesusdelnorte.citasync.service.clinica.dto.PersonaDtos.ActualizarPersonaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PersonaDtos.DatosPersonaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PersonaDtos.PersonaResponseDto;

public final class MedicoDtos {

    private static final String SIN_ESPECIALIDADES = "Debe indicar al menos una especialidad.";

    private MedicoDtos() {}

    public record CrearMedicoDto(
        @NotNull(message = Mensajes.OBLIGATORIO) @Valid DatosPersonaDto persona,
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(min = 3, max = 20, message = Mensajes.LONGITUD_RANGO) String codigoColegiatura,
        @Size(max = 30, message = Mensajes.LONGITUD_MAXIMA) String rne,
        @Size(min = 1, message = SIN_ESPECIALIDADES) List<Long> especialidadIds,
        Boolean activo
    ) {
        public CrearMedicoDto {
            especialidadIds = especialidadIds == null ? List.of() : especialidadIds;
            activo = activo == null || activo;
        }
    }

    public record ActualizarMedicoDto(
        @NotNull(message = Mensajes.OBLIGATORIO) @Valid ActualizarPersonaDto persona,
        @Size(max = 30, message = Mensajes.LONGITUD_MAXIMA) String rne,
        @Size(min = 1, message = SIN_ESPECIALIDADES) List<Long> especialidadIds,
        Boolean activo
    ) {
        public ActualizarMedicoDto {
            especialidadIds = especialidadIds == null ? List.of() : especialidadIds;
            activo = activo == null || activo;
        }
    }

    public record MedicoResponseDto(
        Long id,
        String codigoColegiatura,
        String rne,
        boolean activo,
        PersonaResponseDto persona,
        List<MedicoEspecialidadResponseDto> especialidades,
        @JsonUnwrapped Auditoria auditoria
    ) {}

    public record MedicoEspecialidadResponseDto(
        Long id,
        Long especialidadId,
        String especialidadNombre,
        boolean activo,
        @JsonUnwrapped Auditoria auditoria
    ) {}

    public record HorarioMedicoDto(
        @NotNull(message = Mensajes.OBLIGATORIO) DiaSemana diaSemana,
        @NotBlank(message = Mensajes.OBLIGATORIO) @Pattern(regexp = Mensajes.PATRON_HORA, message = Mensajes.HORA) String horaInicio,
        @NotBlank(message = Mensajes.OBLIGATORIO) @Pattern(regexp = Mensajes.PATRON_HORA, message = Mensajes.HORA) String horaFin,
        @Min(value = 5, message = "El campo %s debe estar entre 5 y 240.")
        @Max(value = 240, message = "El campo %s debe estar entre 5 y 240.")
        Integer duracionCitaMinutos,
        @Size(max = 20, message = Mensajes.LONGITUD_MAXIMA) String consultorio,
        Boolean activo
    ) {
        public HorarioMedicoDto {
            duracionCitaMinutos = duracionCitaMinutos == null ? 30 : duracionCitaMinutos;
            activo = activo == null || activo;
        }
    }

    public record HorarioMedicoResponseDto(
        Long id,
        Long medicoId,
        DiaSemana diaSemana,
        String horaInicio,
        String horaFin,
        int duracionCitaMinutos,
        String consultorio,
        boolean activo,
        @JsonUnwrapped Auditoria auditoria
    ) {}
}
