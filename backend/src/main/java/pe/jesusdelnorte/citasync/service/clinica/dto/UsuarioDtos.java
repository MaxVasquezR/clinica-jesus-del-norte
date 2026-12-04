package pe.jesusdelnorte.citasync.service.clinica.dto;

import com.fasterxml.jackson.annotation.JsonUnwrapped;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoRol;
import pe.jesusdelnorte.citasync.service.clinica.dto.PersonaDtos.DatosPersonaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PersonaDtos.PersonaResponseDto;

/**
 * Inicio de sesión y cuentas del personal.
 */
public final class UsuarioDtos {

    private UsuarioDtos() {}

    public record LoginDto(
        @NotBlank(message = Mensajes.OBLIGATORIO) String username,
        @NotBlank(message = Mensajes.OBLIGATORIO) String contrasena
    ) {}

    public record RefreshDto(@NotBlank(message = Mensajes.OBLIGATORIO) String refreshToken) {}

    public record LoginResponseDto(String token, String tipoToken, String refreshToken, LocalDateTime expira, UsuarioResponseDto usuario) {}

    public record CrearUsuarioDto(
        @NotNull(message = Mensajes.OBLIGATORIO) @Valid DatosPersonaDto persona,
        @NotNull(message = "Debe indicar un rol válido.") @Min(value = 1, message = "Debe indicar un rol válido.") Long rolId,
        @NotBlank(message = Mensajes.OBLIGATORIO)
        @Pattern(
            regexp = "^[a-z0-9._]{4,50}$",
            message = "El campo %s debe tener de 4 a 50 caracteres: minúsculas, números, punto o guion bajo."
        )
        String username,
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(min = 8, max = 64, message = Mensajes.LONGITUD_RANGO) String contrasena
    ) {}

    public record ActualizarUsuarioDto(
        @NotNull(message = "Debe indicar un rol válido.") @Min(value = 1, message = "Debe indicar un rol válido.") Long rolId,
        Boolean activo
    ) {
        public ActualizarUsuarioDto {
            activo = activo == null || activo;
        }
    }

    public record CambiarContrasenaDto(
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(min = 8, max = 64, message = Mensajes.LONGITUD_RANGO) String contrasena
    ) {}

    public record UsuarioResponseDto(
        Long id,
        String username,
        Long rolId,
        TipoRol rol,
        boolean activo,
        int intentosFallidos,
        LocalDateTime bloqueadoHasta,
        LocalDateTime ultimoAcceso,
        PersonaResponseDto persona,
        @JsonUnwrapped Auditoria auditoria
    ) {}

    public record RolResponseDto(Long id, TipoRol nombre, String descripcion, boolean activo, @JsonUnwrapped Auditoria auditoria) {}
}
