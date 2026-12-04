package pe.jesusdelnorte.citasync.service.clinica;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.domain.Especialidad;
import pe.jesusdelnorte.citasync.domain.HorarioMedico;
import pe.jesusdelnorte.citasync.domain.Medico;
import pe.jesusdelnorte.citasync.domain.Paciente;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;
import pe.jesusdelnorte.citasync.repository.CitaMedicaRepository;
import pe.jesusdelnorte.citasync.repository.EspecialidadRepository;
import pe.jesusdelnorte.citasync.repository.HistorialCitaRepository;
import pe.jesusdelnorte.citasync.repository.HorarioMedicoRepository;
import pe.jesusdelnorte.citasync.repository.MedicoEspecialidadRepository;
import pe.jesusdelnorte.citasync.repository.MedicoRepository;
import pe.jesusdelnorte.citasync.repository.PacienteRepository;
import pe.jesusdelnorte.citasync.service.clinica.dto.Auditoria;
import pe.jesusdelnorte.citasync.service.clinica.dto.CitaDtos.ActualizarCitaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CitaDtos.CambiarEstadoCitaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CitaDtos.CancelarCitaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CitaDtos.CitaResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CitaDtos.CrearCitaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CitaDtos.HistorialCitaResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PagedResult;
import pe.jesusdelnorte.citasync.service.clinica.error.ConflictoException;
import pe.jesusdelnorte.citasync.service.clinica.error.ReglaNegocioException;

/**
 * Agenda de citas: reservar, reprogramar, confirmar, registrar la llegada y cancelar.
 */
@Service
@Transactional
public class CitaServicio {

    private static final int MAXIMO_MINUTOS_CITA = 240;

    // Estados que solo asigna el flujo clínico, nunca un PATCH manual.
    private static final Map<EstadoCita, String> ESTADOS_DEL_FLUJO = Map.of(
        EstadoCita.EN_TRIAJE,
        "Se asigna al registrar el triaje.",
        EstadoCita.EN_ATENCION,
        "Se asigna cuando el médico inicia la atención.",
        EstadoCita.FINALIZADA,
        "Se asigna cuando el médico completa la atención."
    );

    private final CitaMedicaRepository citaMedicaRepository;
    private final HistorialCitaRepository historialCitaRepository;
    private final PacienteRepository pacienteRepository;
    private final MedicoRepository medicoRepository;
    private final EspecialidadRepository especialidadRepository;
    private final MedicoEspecialidadRepository medicoEspecialidadRepository;
    private final HorarioMedicoRepository horarioMedicoRepository;
    private final CitaFlujo flujo;

    public CitaServicio(
        CitaMedicaRepository citaMedicaRepository,
        HistorialCitaRepository historialCitaRepository,
        PacienteRepository pacienteRepository,
        MedicoRepository medicoRepository,
        EspecialidadRepository especialidadRepository,
        MedicoEspecialidadRepository medicoEspecialidadRepository,
        HorarioMedicoRepository horarioMedicoRepository,
        CitaFlujo flujo
    ) {
        this.citaMedicaRepository = citaMedicaRepository;
        this.historialCitaRepository = historialCitaRepository;
        this.pacienteRepository = pacienteRepository;
        this.medicoRepository = medicoRepository;
        this.especialidadRepository = especialidadRepository;
        this.medicoEspecialidadRepository = medicoEspecialidadRepository;
        this.horarioMedicoRepository = horarioMedicoRepository;
        this.flujo = flujo;
    }

    @Transactional(readOnly = true)
    public PagedResult<CitaResponseDto> listar(int page, int size, EstadoCita estado, Long medicoId, Long pacienteId) {
        var solicitud = Paginador.solicitud(page, size, Sort.by(Sort.Order.desc("fechaHoraCita"), Sort.Order.desc("id")));
        return Paginador.crear(citaMedicaRepository.buscar(estado, medicoId, pacienteId, solicitud), CitaServicio::map);
    }

    @Transactional(readOnly = true)
    public CitaResponseDto obtenerPorId(Long id) {
        return map(flujo.obtener(id));
    }

    public CitaResponseDto crear(CrearCitaDto dto) {
        Paciente paciente = pacienteRepository
            .findById(dto.pacienteId())
            .filter(Paciente::getActivo)
            .orElseThrow(() -> new ReglaNegocioException("El paciente con ID " + dto.pacienteId() + " no existe o está inactivo."));
        Medico medico = medicoRepository
            .findById(dto.medicoId())
            .filter(Medico::getActivo)
            .orElseThrow(() -> new ReglaNegocioException("El médico con ID " + dto.medicoId() + " no existe o está inactivo."));
        Especialidad especialidad = especialidadRepository
            .findById(dto.especialidadId())
            .filter(Especialidad::getActivo)
            .orElseThrow(() -> new ReglaNegocioException("La especialidad con ID " + dto.especialidadId() + " no existe o está inactiva."));
        if (!medicoEspecialidadRepository.existsByMedicoIdAndEspecialidadIdAndActivoTrue(medico.getId(), especialidad.getId())) {
            throw new ReglaNegocioException(
                "El médico con ID " + medico.getId() + " no atiende la especialidad con ID " + especialidad.getId() + "."
            );
        }

        LocalDateTime fechaHora = dto.fechaHoraCita();
        validarHorario(medico.getId(), fechaHora, null);

        CitaMedica cita = new CitaMedica()
            .codigoCita("CJN-%d-%04d".formatted(Horas.hoy().getYear(), citaMedicaRepository.count() + 1))
            .paciente(paciente)
            .medico(medico)
            .especialidad(especialidad)
            .fechaHoraCita(Horas.instante(fechaHora))
            .motivoConsulta(Texto.limpiar(dto.motivoConsulta()))
            .precioConsulta(especialidad.getPrecioBase())
            .estado(EstadoCita.SOLICITADA);

        return map(flujo.registrar(cita));
    }

    public CitaResponseDto actualizar(Long id, ActualizarCitaDto dto) {
        CitaMedica cita = flujo.obtener(id);

        boolean reprogramable = cita.getEstado() == EstadoCita.SOLICITADA || cita.getEstado() == EstadoCita.CONFIRMADA;
        if (!reprogramable || cita.getFechaHoraLlegada() != null) {
            throw new ReglaNegocioException("Solo se reprograma una cita Solicitada o Confirmada antes de la llegada del paciente.");
        }

        if (dto.fechaHoraCita() != null) {
            validarHorario(cita.getMedico().getId(), dto.fechaHoraCita(), cita.getId());
            cita.setFechaHoraCita(Horas.instante(dto.fechaHoraCita()));
        }
        if (dto.motivoConsulta() != null) {
            cita.setMotivoConsulta(Texto.limpiar(dto.motivoConsulta()));
        }

        return map(citaMedicaRepository.saveAndFlush(cita));
    }

    public CitaResponseDto cambiarEstado(Long id, CambiarEstadoCitaDto dto) {
        CitaMedica cita = flujo.obtener(id);

        String motivo = ESTADOS_DEL_FLUJO.get(dto.estado());
        if (motivo != null) {
            throw new ReglaNegocioException("El estado " + Enumeraciones.nombre(dto.estado()) + " no se asigna a mano. " + motivo);
        }
        if (dto.estado() == EstadoCita.NO_ASISTIO && cita.getFechaHoraLlegada() != null) {
            throw new ReglaNegocioException("El paciente ya llegó: no se puede marcar como NoAsistio.");
        }

        flujo.cambiarEstado(cita, dto.estado(), dto.observacion());
        return map(cita);
    }

    public CitaResponseDto cancelar(Long id, CancelarCitaDto dto) {
        CitaMedica cita = flujo.obtener(id);
        flujo.cambiarEstado(cita, EstadoCita.CANCELADA, dto.observacionCancelacion());
        return map(cita);
    }

    public CitaResponseDto registrarLlegada(Long id) {
        CitaMedica cita = flujo.obtener(id);

        if (cita.getEstado() != EstadoCita.CONFIRMADA) {
            throw new ReglaNegocioException(
                "Solo se registra la llegada de una cita Confirmada (estado actual: " + Enumeraciones.nombre(cita.getEstado()) + ")."
            );
        }
        if (cita.getFechaHoraLlegada() != null) {
            throw new ConflictoException(
                "La llegada ya se registró a las " + Horas.local(cita.getFechaHoraLlegada()).format(Horas.HH_MM) + "."
            );
        }

        cita.setFechaHoraLlegada(Horas.instante(Horas.ahora()));
        return map(citaMedicaRepository.saveAndFlush(cita));
    }

    @Transactional(readOnly = true)
    public List<HistorialCitaResponseDto> historial(Long id) {
        flujo.obtener(id);
        return historialCitaRepository
            .findAllByCitaIdOrderById(id)
            .stream()
            .map(h ->
                new HistorialCitaResponseDto(h.getId(), id, h.getEstadoAnterior(), h.getEstadoNuevo(), h.getObservacion(), Auditoria.de(h))
            )
            .toList();
    }

    // La cita debe caer dentro de un bloque activo del médico y no cruzarse con otra de sus citas.
    private void validarHorario(Long medicoId, LocalDateTime fechaHora, Long excluirCitaId) {
        if (!fechaHora.isAfter(Horas.ahora())) {
            throw new ReglaNegocioException("La fecha y hora de la cita debe ser futura.");
        }

        HorarioMedico horario = buscarHorario(medicoId, fechaHora).orElseThrow(() ->
            new ReglaNegocioException(
                "El médico no atiende el " +
                    Enumeraciones.nombre(Horas.diaDe(fechaHora)) +
                    " a las " +
                    fechaHora.format(Horas.HH_MM) +
                    ". Revise su horario en GET /api/medicos/" +
                    medicoId +
                    "/horarios."
            )
        );

        LocalDateTime inicio = fechaHora;
        LocalDateTime fin = fechaHora.plusMinutes(horario.getDuracionCitaMinutos());
        // La base trae las citas vigentes del médico en la ventana posible (una cita dura como máximo 240 min);
        // el cruce exacto, que depende de la duración de cada bloque, se calcula aquí.
        citaMedicaRepository
            .findVigentesDelMedico(medicoId, excluirCitaId, Horas.instante(inicio.minusMinutes(MAXIMO_MINUTOS_CITA)), Horas.instante(fin))
            .stream()
            .filter(otra -> {
                LocalDateTime otraInicio = Horas.local(otra.getFechaHoraCita());
                int duracion = buscarHorario(medicoId, otraInicio)
                    .map(HorarioMedico::getDuracionCitaMinutos)
                    .orElse(horario.getDuracionCitaMinutos());
                return inicio.isBefore(otraInicio.plusMinutes(duracion));
            })
            .findFirst()
            .ifPresent(cruce -> {
                throw new ConflictoException(
                    "El médico ya tiene la cita " +
                        cruce.getCodigoCita() +
                        " a las " +
                        Horas.local(cruce.getFechaHoraCita()).format(Horas.HH_MM) +
                        " (posible overbooking)."
                );
            });
    }

    private Optional<HorarioMedico> buscarHorario(Long medicoId, LocalDateTime fechaHora) {
        int minuto = Horas.minutos(fechaHora);
        return horarioMedicoRepository
            .findAllByMedicoIdAndDiaSemanaAndActivoTrueOrderById(medicoId, Horas.diaDe(fechaHora))
            .stream()
            .filter(h -> Horas.minutos(h.getHoraInicio()) <= minuto && minuto + h.getDuracionCitaMinutos() <= Horas.minutos(h.getHoraFin()))
            .findFirst();
    }

    static CitaResponseDto map(CitaMedica c) {
        return new CitaResponseDto(
            c.getId(),
            c.getCodigoCita(),
            c.getPaciente().getId(),
            PersonaServicio.nombreCompleto(c.getPaciente().getPersona()),
            c.getMedico().getId(),
            PersonaServicio.nombreCompleto(c.getMedico().getPersona()),
            c.getEspecialidad().getId(),
            c.getEspecialidad().getNombre(),
            Horas.local(c.getFechaHoraCita()),
            c.getMotivoConsulta(),
            c.getPrecioConsulta(),
            c.getEstado(),
            Horas.local(c.getFechaHoraLlegada()),
            c.getObservacionCancelacion(),
            Auditoria.de(c)
        );
    }
}
