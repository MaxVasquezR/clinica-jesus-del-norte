package pe.jesusdelnorte.citasync.web.rest.clinica;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.jesusdelnorte.citasync.service.clinica.AuthServicio;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.LoginDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.LoginResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.RefreshDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.UsuarioResponseDto;

/**
 * Inicio de sesión del personal. Devuelve el token JWT que se envía como "Authorization: Bearer {token}".
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthServicio authServicio;

    public AuthController(AuthServicio authServicio) {
        this.authServicio = authServicio;
    }

    /** Inicia sesión. Tres intentos fallidos bloquean el usuario 15 minutos. */
    @PostMapping("/login")
    public ApiResponse<LoginResponseDto> login(@Valid @RequestBody LoginDto dto) {
        return ApiResponse.ok(authServicio.login(dto), "Sesión iniciada correctamente.");
    }

    /** Entrega otro access token con el refresh token. El refresh token usado deja de servir. */
    @PostMapping("/refresh")
    public ApiResponse<LoginResponseDto> refresh(@Valid @RequestBody RefreshDto dto) {
        return ApiResponse.ok(authServicio.refrescar(dto), "Token renovado correctamente.");
    }

    /** Datos del usuario de la sesión. */
    @GetMapping("/perfil")
    public ApiResponse<UsuarioResponseDto> perfil() {
        return ApiResponse.ok(authServicio.perfil());
    }
}
