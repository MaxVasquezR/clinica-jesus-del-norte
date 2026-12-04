package pe.jesusdelnorte.citasync.web.rest.clinica;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoRol;
import pe.jesusdelnorte.citasync.service.clinica.UsuarioServicio;
import pe.jesusdelnorte.citasync.service.clinica.dto.PagedResult;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.ActualizarUsuarioDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.CambiarContrasenaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.CrearUsuarioDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.RolResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.UsuarioResponseDto;

/**
 * Cuentas del personal y sus roles. Solo Administración.
 */
@RestController
@RolPermitido(TipoRol.ADMINISTRADOR)
public class UsuariosController {

    private final UsuarioServicio usuarioServicio;

    public UsuariosController(UsuarioServicio usuarioServicio) {
        this.usuarioServicio = usuarioServicio;
    }

    /** Roles disponibles: quién puede usar el sistema. */
    @GetMapping("/api/roles")
    public ApiResponse<List<RolResponseDto>> roles() {
        return ApiResponse.ok(usuarioServicio.listarRoles());
    }

    @GetMapping("/api/usuarios")
    public ApiResponse<PagedResult<UsuarioResponseDto>> listar(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size
    ) {
        return ApiResponse.ok(usuarioServicio.listar(page, size), "Usuarios obtenidos correctamente.");
    }

    @GetMapping("/api/usuarios/{id}")
    public ApiResponse<UsuarioResponseDto> obtener(@PathVariable Long id) {
        return ApiResponse.ok(usuarioServicio.obtenerPorId(id));
    }

    /** Crea un usuario. Si la persona ya existe por documento, se reutiliza. */
    @PostMapping("/api/usuarios")
    public ResponseEntity<ApiResponse<UsuarioResponseDto>> crear(@Valid @RequestBody CrearUsuarioDto dto) {
        UsuarioResponseDto data = usuarioServicio.crear(dto);
        return ResponseEntity.created(URI.create("/api/usuarios/" + data.id())).body(ApiResponse.ok(data, "Usuario creado correctamente."));
    }

    /** Cambia el rol o activa/desactiva un usuario. */
    @PutMapping("/api/usuarios/{id}")
    public ApiResponse<UsuarioResponseDto> actualizar(@PathVariable Long id, @Valid @RequestBody ActualizarUsuarioDto dto) {
        return ApiResponse.ok(usuarioServicio.actualizar(id, dto), "Usuario actualizado correctamente.");
    }

    /** Quita el bloqueo por intentos fallidos. */
    @PatchMapping("/api/usuarios/{id}/desbloquear")
    public ApiResponse<UsuarioResponseDto> desbloquear(@PathVariable Long id) {
        return ApiResponse.ok(usuarioServicio.desbloquear(id), "Usuario desbloqueado correctamente.");
    }

    /** Asigna una contraseña nueva (se guarda solo su hash). */
    @PatchMapping("/api/usuarios/{id}/contrasena")
    public ApiResponse<UsuarioResponseDto> cambiarContrasena(@PathVariable Long id, @Valid @RequestBody CambiarContrasenaDto dto) {
        return ApiResponse.ok(usuarioServicio.cambiarContrasena(id, dto), "Contraseña actualizada correctamente.");
    }
}
