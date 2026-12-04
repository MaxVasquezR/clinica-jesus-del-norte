package pe.jesusdelnorte.citasync.service.clinica;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Usuario;
import pe.jesusdelnorte.citasync.repository.UsuarioRepository;
import pe.jesusdelnorte.citasync.security.GeneradorTokens;
import pe.jesusdelnorte.citasync.security.GeneradorTokens.TokenEmitido;
import pe.jesusdelnorte.citasync.security.SecurityUtils;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.LoginDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.LoginResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.RefreshDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.UsuarioResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.error.NoAutorizadoException;

/**
 * Inicio de sesión del personal: tres intentos fallidos bloquean al usuario 15 minutos. Cada refresh token
 * sirve una sola vez: al usarlo se reemplaza por otro.
 */
@Service
@Transactional
public class AuthServicio {

    private static final int MAXIMO_INTENTOS = 3;
    private static final int MINUTOS_BLOQUEO = 15;
    private static final String CREDENCIALES_INVALIDAS = "Usuario o contraseña incorrectos.";

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final GeneradorTokens generadorTokens;

    public AuthServicio(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, GeneradorTokens generadorTokens) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.generadorTokens = generadorTokens;
    }

    // El intento fallido debe quedar guardado aunque la respuesta sea un error.
    @Transactional(noRollbackFor = NoAutorizadoException.class)
    public LoginResponseDto login(LoginDto dto) {
        String username = dto.username().trim().toLowerCase(Locale.ROOT);
        Usuario usuario = usuarioRepository
            .findOneWithToOneRelationshipsByUsername(username)
            .orElseThrow(() -> new NoAutorizadoException(CREDENCIALES_INVALIDAS));

        if (!usuario.getActivo()) {
            throw new NoAutorizadoException("El usuario está desactivado. Comuníquese con Administración.");
        }

        Instant ahora = Instant.now();
        if (usuario.getBloqueadoHasta() != null && usuario.getBloqueadoHasta().isAfter(ahora)) {
            throw new NoAutorizadoException(
                "Usuario bloqueado por intentos fallidos hasta las " +
                    Horas.local(usuario.getBloqueadoHasta()).format(Horas.HH_MM) +
                    ". Administración puede desbloquearlo."
            );
        }
        if (usuario.getBloqueadoHasta() != null) {
            // El bloqueo venció: el usuario vuelve a tener todos sus intentos.
            usuario.setBloqueadoHasta(null);
            usuario.setIntentosFallidos(0);
        }

        if (!passwordEncoder.matches(dto.contrasena(), usuario.getContrasenaHash())) {
            usuario.setIntentosFallidos(usuario.getIntentosFallidos() + 1);
            boolean bloqueado = usuario.getIntentosFallidos() >= MAXIMO_INTENTOS;
            if (bloqueado) {
                usuario.setBloqueadoHasta(ahora.plus(MINUTOS_BLOQUEO, ChronoUnit.MINUTES));
            }
            usuarioRepository.saveAndFlush(usuario);
            throw new NoAutorizadoException(
                bloqueado
                    ? "Tercer intento fallido: el usuario queda bloqueado " + MINUTOS_BLOQUEO + " minutos."
                    : CREDENCIALES_INVALIDAS + " Le quedan " + (MAXIMO_INTENTOS - usuario.getIntentosFallidos()) + " intento(s)."
            );
        }

        if (!usuario.getRol().getActivo()) {
            throw new NoAutorizadoException("El rol del usuario está inactivo. Comuníquese con Administración.");
        }

        if (passwordEncoder.upgradeEncoding(usuario.getContrasenaHash())) {
            usuario.setContrasenaHash(passwordEncoder.encode(dto.contrasena()));
        }
        usuario.setIntentosFallidos(0);
        usuario.setUltimoAcceso(ahora);
        return emitir(usuario);
    }

    @Transactional(noRollbackFor = NoAutorizadoException.class)
    public LoginResponseDto refrescar(RefreshDto dto) {
        Instant ahora = Instant.now();
        Usuario usuario = usuarioRepository
            .findOneByRefreshTokenHash(generadorTokens.hash(dto.refreshToken().trim()))
            .filter(u -> u.getRefreshTokenExpira() != null && u.getRefreshTokenExpira().isAfter(ahora))
            .orElseThrow(() -> new NoAutorizadoException("El refresh token no es válido o ya venció. Inicie sesión nuevamente."));

        boolean bloqueado = usuario.getBloqueadoHasta() != null && usuario.getBloqueadoHasta().isAfter(ahora);
        if (!usuario.getActivo() || !usuario.getRol().getActivo() || bloqueado) {
            throw new NoAutorizadoException("El usuario ya no puede iniciar sesión. Comuníquese con Administración.");
        }

        return emitir(usuario);
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDto perfil() {
        return SecurityUtils.getCurrentUserLogin()
            .flatMap(usuarioRepository::findOneWithToOneRelationshipsByUsername)
            .map(UsuarioServicio::map)
            .orElseThrow(() -> new NoAutorizadoException("Debe iniciar sesión."));
    }

    // Entrega el access token y un refresh token nuevo; el anterior deja de servir.
    private LoginResponseDto emitir(Usuario usuario) {
        String refresh = generadorTokens.refreshToken();
        usuario.setRefreshTokenHash(generadorTokens.hash(refresh));
        usuario.setRefreshTokenExpira(Instant.now().plus(GeneradorTokens.DIAS_REFRESH, ChronoUnit.DAYS));
        usuarioRepository.saveAndFlush(usuario);

        TokenEmitido token = generadorTokens.accessToken(usuario);
        return new LoginResponseDto(token.token(), "Bearer", refresh, Horas.local(token.expira()), UsuarioServicio.map(usuario));
    }
}
