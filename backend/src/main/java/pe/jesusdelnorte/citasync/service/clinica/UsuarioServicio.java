package pe.jesusdelnorte.citasync.service.clinica;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Persona;
import pe.jesusdelnorte.citasync.domain.Rol;
import pe.jesusdelnorte.citasync.domain.Usuario;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoRol;
import pe.jesusdelnorte.citasync.repository.MedicoRepository;
import pe.jesusdelnorte.citasync.repository.RolRepository;
import pe.jesusdelnorte.citasync.repository.UsuarioRepository;
import pe.jesusdelnorte.citasync.security.SecurityUtils;
import pe.jesusdelnorte.citasync.service.clinica.dto.Auditoria;
import pe.jesusdelnorte.citasync.service.clinica.dto.PagedResult;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.ActualizarUsuarioDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.CambiarContrasenaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.CrearUsuarioDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.RolResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.UsuarioDtos.UsuarioResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.error.ConflictoException;
import pe.jesusdelnorte.citasync.service.clinica.error.NoEncontradoException;
import pe.jesusdelnorte.citasync.service.clinica.error.ReglaNegocioException;

/**
 * Cuentas del personal. La contraseña se guarda solo como hash BCrypt.
 */
@Service
@Transactional
public class UsuarioServicio {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final MedicoRepository medicoRepository;
    private final PersonaServicio personaServicio;
    private final PasswordEncoder passwordEncoder;

    public UsuarioServicio(
        UsuarioRepository usuarioRepository,
        RolRepository rolRepository,
        MedicoRepository medicoRepository,
        PersonaServicio personaServicio,
        PasswordEncoder passwordEncoder
    ) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.medicoRepository = medicoRepository;
        this.personaServicio = personaServicio;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional(readOnly = true)
    public PagedResult<UsuarioResponseDto> listar(int page, int size) {
        return Paginador.crear(usuarioRepository.findAll(Paginador.solicitud(page, size, Sort.by("id"))), UsuarioServicio::map);
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDto obtenerPorId(Long id) {
        return map(obtener(id));
    }

    public UsuarioResponseDto crear(CrearUsuarioDto dto) {
        Rol rol = obtenerRolActivo(dto.rolId());
        String username = dto.username().trim().toLowerCase(Locale.ROOT);

        if (usuarioRepository.existsByUsername(username)) {
            throw new ConflictoException("El nombre de usuario '" + username + "' ya existe.");
        }

        Optional<Persona> existente = personaServicio.buscarPorDocumento(dto.persona().tipoDocumento(), dto.persona().numeroDocumento());
        existente
            .flatMap(persona -> usuarioRepository.findOneByPersonaId(persona.getId()))
            .ifPresent(otro -> {
                throw new ConflictoException(
                    "La persona con documento " +
                        existente.orElseThrow().getNumeroDocumento() +
                        " ya tiene el usuario '" +
                        otro.getUsername() +
                        "'."
                );
            });
        validarRolMedico(rol, existente.map(Persona::getId).orElse(null));

        Persona persona = personaServicio.obtenerOCrear(dto.persona());
        Usuario usuario = new Usuario()
            .persona(persona)
            .rol(rol)
            .username(username)
            .contrasenaHash(passwordEncoder.encode(dto.contrasena()))
            .activo(true)
            .intentosFallidos(0);

        return map(usuarioRepository.saveAndFlush(usuario));
    }

    public UsuarioResponseDto actualizar(Long id, ActualizarUsuarioDto dto) {
        Usuario usuario = obtener(id);
        Rol rol = obtenerRolActivo(dto.rolId());
        validarRolMedico(rol, usuario.getPersona().getId());

        boolean esLaSesion = SecurityUtils.getCurrentUserLogin().filter(usuario.getUsername()::equals).isPresent();
        if (!dto.activo() && esLaSesion) {
            throw new ReglaNegocioException("No puede desactivar su propio usuario.");
        }

        usuario.setRol(rol);
        usuario.setActivo(dto.activo());
        return map(usuarioRepository.saveAndFlush(usuario));
    }

    public UsuarioResponseDto desbloquear(Long id) {
        Usuario usuario = obtener(id);
        usuario.setIntentosFallidos(0);
        usuario.setBloqueadoHasta(null);
        return map(usuarioRepository.saveAndFlush(usuario));
    }

    public UsuarioResponseDto cambiarContrasena(Long id, CambiarContrasenaDto dto) {
        Usuario usuario = obtener(id);
        usuario.setContrasenaHash(passwordEncoder.encode(dto.contrasena()));
        usuario.setIntentosFallidos(0);
        usuario.setBloqueadoHasta(null);
        // Con la contraseña nueva, el refresh token anterior deja de servir.
        usuario.setRefreshTokenHash(null);
        usuario.setRefreshTokenExpira(null);
        return map(usuarioRepository.saveAndFlush(usuario));
    }

    @Transactional(readOnly = true)
    public List<RolResponseDto> listarRoles() {
        return rolRepository
            .findAll(Sort.by("id"))
            .stream()
            .map(r -> new RolResponseDto(r.getId(), r.getNombre(), r.getDescripcion(), r.getActivo(), Auditoria.de(r)))
            .toList();
    }

    private Usuario obtener(Long id) {
        return usuarioRepository.findById(id).orElseThrow(() -> new NoEncontradoException("No se encontró el usuario con ID " + id + "."));
    }

    private Rol obtenerRolActivo(Long rolId) {
        return rolRepository
            .findById(rolId)
            .filter(Rol::getActivo)
            .orElseThrow(() -> new ReglaNegocioException("El rol con ID " + rolId + " no existe o está inactivo."));
    }

    // Un usuario con rol Medico debe corresponder a una persona registrada como médico.
    private void validarRolMedico(Rol rol, Long personaId) {
        if (rol.getNombre() == TipoRol.MEDICO && (personaId == null || !medicoRepository.existsByPersonaId(personaId))) {
            throw new ReglaNegocioException("Para el rol Medico, la persona debe estar registrada antes como médico.");
        }
    }

    static UsuarioResponseDto map(Usuario u) {
        return new UsuarioResponseDto(
            u.getId(),
            u.getUsername(),
            u.getRol().getId(),
            u.getRol().getNombre(),
            u.getActivo(),
            u.getIntentosFallidos(),
            Horas.local(u.getBloqueadoHasta()),
            Horas.local(u.getUltimoAcceso()),
            PersonaServicio.map(u.getPersona()),
            Auditoria.de(u)
        );
    }
}
