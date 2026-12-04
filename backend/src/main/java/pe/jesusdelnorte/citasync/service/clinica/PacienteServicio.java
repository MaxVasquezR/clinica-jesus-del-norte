package pe.jesusdelnorte.citasync.service.clinica;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Aseguradora;
import pe.jesusdelnorte.citasync.domain.Paciente;
import pe.jesusdelnorte.citasync.domain.Persona;
import pe.jesusdelnorte.citasync.repository.AseguradoraRepository;
import pe.jesusdelnorte.citasync.repository.PacienteRepository;
import pe.jesusdelnorte.citasync.service.clinica.dto.Auditoria;
import pe.jesusdelnorte.citasync.service.clinica.dto.PacienteDtos.ActualizarPacienteDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PacienteDtos.CrearPacienteDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PacienteDtos.PacienteResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PagedResult;
import pe.jesusdelnorte.citasync.service.clinica.error.ConflictoException;
import pe.jesusdelnorte.citasync.service.clinica.error.NoEncontradoException;
import pe.jesusdelnorte.citasync.service.clinica.error.ReglaNegocioException;

@Service
@Transactional
public class PacienteServicio {

    private final PacienteRepository pacienteRepository;
    private final AseguradoraRepository aseguradoraRepository;
    private final PersonaServicio personaServicio;

    public PacienteServicio(
        PacienteRepository pacienteRepository,
        AseguradoraRepository aseguradoraRepository,
        PersonaServicio personaServicio
    ) {
        this.pacienteRepository = pacienteRepository;
        this.aseguradoraRepository = aseguradoraRepository;
        this.personaServicio = personaServicio;
    }

    @Transactional(readOnly = true)
    public PagedResult<PacienteResponseDto> listar(int page, int size) {
        return Paginador.crear(pacienteRepository.findAll(Paginador.solicitud(page, size, Sort.by("id"))), PacienteServicio::map);
    }

    @Transactional(readOnly = true)
    public PacienteResponseDto obtenerPorId(Long id) {
        return map(obtener(id));
    }

    public PacienteResponseDto crear(CrearPacienteDto dto) {
        Aseguradora aseguradora = validarAseguradora(dto.aseguradoraId());

        personaServicio
            .buscarPorDocumento(dto.persona().tipoDocumento(), dto.persona().numeroDocumento())
            .filter(existente -> pacienteRepository.existsByPersonaId(existente.getId()))
            .ifPresent(existente -> {
                throw new ConflictoException("Ya existe un paciente con documento " + existente.getNumeroDocumento() + ".");
            });

        Persona persona = personaServicio.obtenerOCrear(dto.persona());
        Paciente paciente = new Paciente()
            .persona(persona)
            .codigoPaciente("PAC-%d-%04d".formatted(Horas.hoy().getYear(), pacienteRepository.count() + 1))
            .aseguradora(aseguradora)
            .numeroPoliza(aseguradora != null ? Texto.limpiar(dto.numeroPoliza()) : null)
            .alergias(Texto.limpiar(dto.alergias()))
            .activo(dto.activo());

        return map(pacienteRepository.saveAndFlush(paciente));
    }

    public PacienteResponseDto actualizar(Long id, ActualizarPacienteDto dto) {
        Paciente paciente = obtener(id);
        Aseguradora aseguradora = validarAseguradora(dto.aseguradoraId());

        personaServicio.actualizar(paciente.getPersona(), dto.persona());
        paciente.setAseguradora(aseguradora);
        paciente.setNumeroPoliza(aseguradora != null ? Texto.limpiar(dto.numeroPoliza()) : null);
        paciente.setAlergias(Texto.limpiar(dto.alergias()));
        paciente.setActivo(dto.activo());

        return map(pacienteRepository.saveAndFlush(paciente));
    }

    public void eliminar(Long id) {
        Paciente paciente = obtener(id);
        paciente.setActivo(false);
        pacienteRepository.saveAndFlush(paciente);
    }

    private Paciente obtener(Long id) {
        return pacienteRepository
            .findById(id)
            .orElseThrow(() -> new NoEncontradoException("No se encontró el paciente con ID " + id + "."));
    }

    private Aseguradora validarAseguradora(Long aseguradoraId) {
        if (aseguradoraId == null) {
            return null;
        }
        return aseguradoraRepository
            .findById(aseguradoraId)
            .filter(Aseguradora::getActivo)
            .orElseThrow(() -> new ReglaNegocioException("La aseguradora con ID " + aseguradoraId + " no existe o está inactiva."));
    }

    static PacienteResponseDto map(Paciente p) {
        return new PacienteResponseDto(
            p.getId(),
            p.getCodigoPaciente(),
            p.getAseguradora() == null ? null : p.getAseguradora().getId(),
            p.getAseguradora() == null ? null : p.getAseguradora().getNombre(),
            p.getNumeroPoliza(),
            p.getAlergias(),
            p.getActivo(),
            PersonaServicio.map(p.getPersona()),
            Auditoria.de(p)
        );
    }
}
