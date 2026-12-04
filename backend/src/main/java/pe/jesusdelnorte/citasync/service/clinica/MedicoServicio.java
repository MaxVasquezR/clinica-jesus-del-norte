package pe.jesusdelnorte.citasync.service.clinica;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.Especialidad;
import pe.jesusdelnorte.citasync.domain.HorarioMedico;
import pe.jesusdelnorte.citasync.domain.Medico;
import pe.jesusdelnorte.citasync.domain.MedicoEspecialidad;
import pe.jesusdelnorte.citasync.domain.Persona;
import pe.jesusdelnorte.citasync.repository.EspecialidadRepository;
import pe.jesusdelnorte.citasync.repository.HorarioMedicoRepository;
import pe.jesusdelnorte.citasync.repository.MedicoEspecialidadRepository;
import pe.jesusdelnorte.citasync.repository.MedicoRepository;
import pe.jesusdelnorte.citasync.service.clinica.dto.Auditoria;
import pe.jesusdelnorte.citasync.service.clinica.dto.MedicoDtos.ActualizarMedicoDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.MedicoDtos.CrearMedicoDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.MedicoDtos.HorarioMedicoDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.MedicoDtos.HorarioMedicoResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.MedicoDtos.MedicoEspecialidadResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.MedicoDtos.MedicoResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PagedResult;
import pe.jesusdelnorte.citasync.service.clinica.error.ConflictoException;
import pe.jesusdelnorte.citasync.service.clinica.error.NoEncontradoException;
import pe.jesusdelnorte.citasync.service.clinica.error.ReglaNegocioException;

/**
 * Médicos, sus especialidades y su horario semanal.
 */
@Service
@Transactional
public class MedicoServicio {

    private final MedicoRepository medicoRepository;
    private final MedicoEspecialidadRepository medicoEspecialidadRepository;
    private final EspecialidadRepository especialidadRepository;
    private final HorarioMedicoRepository horarioMedicoRepository;
    private final PersonaServicio personaServicio;

    public MedicoServicio(
        MedicoRepository medicoRepository,
        MedicoEspecialidadRepository medicoEspecialidadRepository,
        EspecialidadRepository especialidadRepository,
        HorarioMedicoRepository horarioMedicoRepository,
        PersonaServicio personaServicio
    ) {
        this.medicoRepository = medicoRepository;
        this.medicoEspecialidadRepository = medicoEspecialidadRepository;
        this.especialidadRepository = especialidadRepository;
        this.horarioMedicoRepository = horarioMedicoRepository;
        this.personaServicio = personaServicio;
    }

    @Transactional(readOnly = true)
    public PagedResult<MedicoResponseDto> listar(int page, int size, Long especialidadId) {
        var solicitud = Paginador.solicitud(page, size, Sort.by("id"));
        var pagina =
            especialidadId == null
                ? medicoRepository.findAll(solicitud)
                : medicoRepository.findAllConEspecialidadActiva(especialidadId, solicitud);
        return Paginador.crear(pagina, this::map);
    }

    @Transactional(readOnly = true)
    public MedicoResponseDto obtenerPorId(Long id) {
        return map(obtener(id));
    }

    public MedicoResponseDto crear(CrearMedicoDto dto) {
        List<Especialidad> especialidades = validarEspecialidades(dto.especialidadIds());
        String colegiatura = dto.codigoColegiatura().trim();

        if (medicoRepository.existsByCodigoColegiatura(colegiatura)) {
            throw new ConflictoException("Ya existe un médico con colegiatura " + colegiatura + ".");
        }
        personaServicio
            .buscarPorDocumento(dto.persona().tipoDocumento(), dto.persona().numeroDocumento())
            .filter(existente -> medicoRepository.existsByPersonaId(existente.getId()))
            .ifPresent(existente -> {
                throw new ConflictoException("Ya existe un médico con documento " + existente.getNumeroDocumento() + ".");
            });

        Persona persona = personaServicio.obtenerOCrear(dto.persona());
        Medico medico = medicoRepository.saveAndFlush(
            new Medico().persona(persona).codigoColegiatura(colegiatura).rne(Texto.limpiar(dto.rne())).activo(dto.activo())
        );

        sincronizarEspecialidades(medico, especialidades);
        return map(medico);
    }

    public MedicoResponseDto actualizar(Long id, ActualizarMedicoDto dto) {
        Medico medico = obtener(id);
        List<Especialidad> especialidades = validarEspecialidades(dto.especialidadIds());

        personaServicio.actualizar(medico.getPersona(), dto.persona());
        medico.setRne(Texto.limpiar(dto.rne()));
        medico.setActivo(dto.activo());
        medicoRepository.saveAndFlush(medico);

        sincronizarEspecialidades(medico, especialidades);
        return map(medico);
    }

    public void eliminar(Long id) {
        Medico medico = obtener(id);
        medico.setActivo(false);
        medicoRepository.saveAndFlush(medico);
    }

    @Transactional(readOnly = true)
    public List<HorarioMedicoResponseDto> listarHorarios(Long medicoId) {
        obtener(medicoId);
        return horarioMedicoRepository
            .findAllByMedicoId(medicoId)
            .stream()
            .sorted(Comparator.comparing(HorarioMedico::getDiaSemana).thenComparing(HorarioMedico::getHoraInicio))
            .map(MedicoServicio::mapHorario)
            .toList();
    }

    public HorarioMedicoResponseDto crearHorario(Long medicoId, HorarioMedicoDto dto) {
        Medico medico = obtener(medicoId);
        validarHorario(medicoId, dto, null);

        HorarioMedico horario = new HorarioMedico().medico(medico);
        asignarHorario(horario, dto);
        return mapHorario(horarioMedicoRepository.saveAndFlush(horario));
    }

    public HorarioMedicoResponseDto actualizarHorario(Long medicoId, Long horarioId, HorarioMedicoDto dto) {
        HorarioMedico horario = obtenerHorario(medicoId, horarioId);
        validarHorario(medicoId, dto, horarioId);
        asignarHorario(horario, dto);
        return mapHorario(horarioMedicoRepository.saveAndFlush(horario));
    }

    public void eliminarHorario(Long medicoId, Long horarioId) {
        HorarioMedico horario = obtenerHorario(medicoId, horarioId);
        horario.setActivo(false);
        horarioMedicoRepository.saveAndFlush(horario);
    }

    private Medico obtener(Long id) {
        return medicoRepository.findById(id).orElseThrow(() -> new NoEncontradoException("No se encontró el médico con ID " + id + "."));
    }

    private HorarioMedico obtenerHorario(Long medicoId, Long horarioId) {
        obtener(medicoId);
        return horarioMedicoRepository
            .findById(horarioId)
            .filter(horario -> horario.getMedico().getId().equals(medicoId))
            .orElseThrow(() -> new NoEncontradoException("El médico " + medicoId + " no tiene un horario con ID " + horarioId + "."));
    }

    private List<Especialidad> validarEspecialidades(List<Long> ids) {
        return ids
            .stream()
            .filter(Objects::nonNull)
            .distinct()
            .map(id ->
                especialidadRepository
                    .findById(id)
                    .filter(Especialidad::getActivo)
                    .orElseThrow(() -> new ReglaNegocioException("La especialidad con ID " + id + " no existe o está inactiva."))
            )
            .toList();
    }

    // Activa las especialidades pedidas y desactiva las demás; nunca borra filas.
    private void sincronizarEspecialidades(Medico medico, List<Especialidad> especialidades) {
        List<MedicoEspecialidad> actuales = medicoEspecialidadRepository.findAllByMedicoIdOrderById(medico.getId());
        for (MedicoEspecialidad vinculo : actuales) {
            boolean debeEstarActivo = especialidades.stream().anyMatch(e -> e.getId().equals(vinculo.getEspecialidad().getId()));
            if (vinculo.getActivo() != debeEstarActivo) {
                vinculo.setActivo(debeEstarActivo);
                medicoEspecialidadRepository.saveAndFlush(vinculo);
            }
        }

        especialidades
            .stream()
            .filter(e -> actuales.stream().noneMatch(vinculo -> vinculo.getEspecialidad().getId().equals(e.getId())))
            .forEach(e -> medicoEspecialidadRepository.saveAndFlush(new MedicoEspecialidad().medico(medico).especialidad(e).activo(true)));
    }

    private void validarHorario(Long medicoId, HorarioMedicoDto dto, Long excluirId) {
        int inicio = Horas.minutos(dto.horaInicio());
        int fin = Horas.minutos(dto.horaFin());

        if (inicio >= fin) {
            throw new ReglaNegocioException("La hora de inicio debe ser anterior a la hora de fin.");
        }
        if (fin - inicio < dto.duracionCitaMinutos()) {
            throw new ReglaNegocioException("El bloque debe durar al menos lo mismo que una cita.");
        }
        if (!dto.activo()) {
            return;
        }

        horarioMedicoRepository
            .findAllByMedicoIdAndDiaSemanaAndActivoTrueOrderById(medicoId, dto.diaSemana())
            .stream()
            .filter(h -> !h.getId().equals(excluirId))
            .filter(h -> inicio < Horas.minutos(h.getHoraFin()) && fin > Horas.minutos(h.getHoraInicio()))
            .findFirst()
            .ifPresent(cruce -> {
                throw new ConflictoException(
                    "El horario se cruza con otro bloque del médico (" +
                        Enumeraciones.nombre(cruce.getDiaSemana()) +
                        " " +
                        cruce.getHoraInicio() +
                        "-" +
                        cruce.getHoraFin() +
                        ")."
                );
            });
    }

    private static void asignarHorario(HorarioMedico horario, HorarioMedicoDto dto) {
        horario.setDiaSemana(dto.diaSemana());
        horario.setHoraInicio(dto.horaInicio());
        horario.setHoraFin(dto.horaFin());
        horario.setDuracionCitaMinutos(dto.duracionCitaMinutos());
        horario.setConsultorio(Texto.limpiar(dto.consultorio()));
        horario.setActivo(dto.activo());
    }

    private MedicoResponseDto map(Medico m) {
        List<MedicoEspecialidadResponseDto> especialidades = medicoEspecialidadRepository
            .findAllByMedicoIdOrderById(m.getId())
            .stream()
            .map(me ->
                new MedicoEspecialidadResponseDto(
                    me.getId(),
                    me.getEspecialidad().getId(),
                    me.getEspecialidad().getNombre(),
                    me.getActivo(),
                    Auditoria.de(me)
                )
            )
            .toList();
        return new MedicoResponseDto(
            m.getId(),
            m.getCodigoColegiatura(),
            m.getRne(),
            m.getActivo(),
            PersonaServicio.map(m.getPersona()),
            especialidades,
            Auditoria.de(m)
        );
    }

    private static HorarioMedicoResponseDto mapHorario(HorarioMedico h) {
        return new HorarioMedicoResponseDto(
            h.getId(),
            h.getMedico().getId(),
            h.getDiaSemana(),
            h.getHoraInicio(),
            h.getHoraFin(),
            h.getDuracionCitaMinutos(),
            h.getConsultorio(),
            h.getActivo(),
            Auditoria.de(h)
        );
    }
}
