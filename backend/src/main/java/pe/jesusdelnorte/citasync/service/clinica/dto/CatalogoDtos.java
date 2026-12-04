package pe.jesusdelnorte.citasync.service.clinica.dto;

import com.fasterxml.jackson.annotation.JsonUnwrapped;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

/**
 * Catálogos que mantiene Administración: aseguradoras, especialidades y diagnósticos CIE-10.
 */
public final class CatalogoDtos {

    private CatalogoDtos() {}

    public record AseguradoraDto(
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(min = 2, max = 100, message = Mensajes.LONGITUD_RANGO) String nombre,
        Boolean activo
    ) {
        public AseguradoraDto {
            activo = activo == null || activo;
        }
    }

    public record AseguradoraResponseDto(Long id, String nombre, boolean activo, @JsonUnwrapped Auditoria auditoria) {}

    public record CrearEspecialidadDto(
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(min = 3, max = 100, message = Mensajes.LONGITUD_RANGO) String nombre,
        @Size(max = 300, message = Mensajes.LONGITUD_MAXIMA) String descripcion,
        @DecimalMin(value = "0", message = "El precio base debe ser mayor o igual a 0.")
        @DecimalMax(value = "99999.99", message = "El precio base debe ser mayor o igual a 0.")
        BigDecimal precioBase,
        Boolean activo
    ) {
        public CrearEspecialidadDto {
            precioBase = precioBase == null ? BigDecimal.ZERO : precioBase;
            activo = activo == null || activo;
        }
    }

    public record ActualizarEspecialidadDto(
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(min = 3, max = 100, message = Mensajes.LONGITUD_RANGO) String nombre,
        @Size(max = 300, message = Mensajes.LONGITUD_MAXIMA) String descripcion,
        @DecimalMin(value = "0", message = "El campo %s debe estar entre 0 y 99999.99.")
        @DecimalMax(value = "99999.99", message = "El campo %s debe estar entre 0 y 99999.99.")
        BigDecimal precioBase,
        Boolean activo
    ) {
        public ActualizarEspecialidadDto {
            precioBase = precioBase == null ? BigDecimal.ZERO : precioBase;
            activo = activo == null || activo;
        }
    }

    public record EspecialidadResponseDto(
        Long id,
        String nombre,
        String descripcion,
        BigDecimal precioBase,
        boolean activo,
        @JsonUnwrapped Auditoria auditoria
    ) {}

    public record CrearCie10Dto(
        @NotBlank(message = Mensajes.OBLIGATORIO)
        @Pattern(
            regexp = "^[A-Z][0-9]{2}(\\.[0-9A-Z]{1,4})?$",
            message = "El campo %s debe ser un código CIE-10 válido, por ejemplo J06.9."
        )
        String codigo,
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(max = 300, message = Mensajes.LONGITUD_MAXIMA) String descripcion,
        Boolean activo
    ) {
        public CrearCie10Dto {
            activo = activo == null || activo;
        }
    }

    public record ActualizarCie10Dto(
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(max = 300, message = Mensajes.LONGITUD_MAXIMA) String descripcion,
        Boolean activo
    ) {
        public ActualizarCie10Dto {
            activo = activo == null || activo;
        }
    }

    public record Cie10ResponseDto(Long id, String codigo, String descripcion, boolean activo, @JsonUnwrapped Auditoria auditoria) {}
}
