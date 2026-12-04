package pe.jesusdelnorte.citasync.service.clinica;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.AtencionDiagnostico;
import pe.jesusdelnorte.citasync.domain.AtencionMedica;
import pe.jesusdelnorte.citasync.domain.Cie10;
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.domain.RecetaDetalle;
import pe.jesusdelnorte.citasync.domain.Triaje;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoAtencion;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;
import pe.jesusdelnorte.citasync.repository.AtencionDiagnosticoRepository;
import pe.jesusdelnorte.citasync.repository.AtencionMedicaRepository;
import pe.jesusdelnorte.citasync.repository.Cie10Repository;
import pe.jesusdelnorte.citasync.repository.MedicoRepository;
import pe.jesusdelnorte.citasync.repository.RecetaDetalleRepository;
import pe.jesusdelnorte.citasync.repository.TriajeRepository;
import pe.jesusdelnorte.citasync.repository.UsuarioRepository;
import pe.jesusdelnorte.citasync.security.SecurityUtils;
import pe.jesusdelnorte.citasync.service.clinica.dto.Auditoria;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.ActualizarAtencionDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.AtencionDiagnosticoResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.AtencionResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.CrearDiagnosticoDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.CrearRecetaDetalleDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.CrearTriajeDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.IniciarAtencionDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.RecetaDetalleResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.TriajeResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.error.ConflictoException;
import pe.jesusdelnorte.citasync.service.clinica.error.NoEncontradoException;
import pe.jesusdelnorte.citasync.service.clinica.error.ProhibidoException;
import pe.jesusdelnorte.citasync.service.clinica.error.ReglaNegocioException;

/**
 * Triaje (Enfermería) y atención, diagnósticos y receta (solo el médico asignado a la cita).
 */
@Service
@Transactional
public class FlujoClinicoServicio {

    private final TriajeRepository triajeRepository;
    private final AtencionMedicaRepository atencionMedicaRepository;
    private final AtencionDiagnosticoRepository atencionDiagnosticoRepository;
    private final RecetaDetalleRepository recetaDetalleRepository;
    private final Cie10Repository cie10Repository;
    private final UsuarioRepository usuarioRepository;
    private final MedicoRepository medicoRepository;
    private final CitaFlujo flujo;

    public FlujoClinicoServicio(
        TriajeRepository triajeRepository,
        AtencionMedicaRepository atencionMedicaRepository,
        AtencionDiagnosticoRepository atencionDiagnosticoRepository,
        RecetaDetalleRepository recetaDetalleRepository,
        Cie10Repository cie10Repository,
        UsuarioRepository usuarioRepository,
        MedicoRepository medicoRepository,
        CitaFlujo flujo
    ) {
        this.triajeRepository = triajeRepository;
        this.atencionMedicaRepository = atencionMedicaRepository;
        this.atencionDiagnosticoRepository = atencionDiagnosticoRepository;
        this.recetaDetalleRepository = recetaDetalleRepository;
        this.cie10Repository = cie10Repository;
        this.usuarioRepository = usuarioRepository;
        this.medicoRepository = medicoRepository;
        this.flujo = flujo;
    }

    public TriajeResponseDto registrarTriaje(Long citaId, CrearTriajeDto dto) {
        CitaMedica cita = flujo.obtener(citaId);

        if (triajeRepository.existsByCitaId(citaId)) {
            throw new ConflictoException("La cita ya tiene un triaje registrado.");
        }
        if (cita.getEstado() != EstadoCita.CONFIRMADA) {
            throw new ReglaNegocioException(
                "Solo se registra triaje en citas Confirmada (estado actual: " + Enumeraciones.nombre(cita.getEstado()) + ")."
            );
        }
        if (cita.getFechaHoraLlegada() == null) {
            throw new ReglaNegocioException("Recepción debe registrar primero la llegada del paciente.");
        }

        Triaje triaje = triajeRepository.saveAndFlush(
            new Triaje()
                .cita(cita)
                .fechaHoraTriaje(Horas.instante(Horas.ahora()))
                .sintomas(Texto.limpiar(dto.sintomas()))
                .presionArterial(Texto.limpiar(dto.presionArterial()))
                .frecuenciaCardiaca(dto.frecuenciaCardiaca())
                .frecuenciaRespiratoria(dto.frecuenciaRespiratoria())
                .saturacionOxigeno(dto.saturacionOxigeno())
                .temperatura(dto.temperatura())
                .pesoKg(dto.pesoKg())
                .tallaCm(dto.tallaCm())
                .prioridad(dto.prioridad())
        );

        flujo.cambiarEstado(cita, EstadoCita.EN_TRIAJE, "Triaje con prioridad " + Enumeraciones.nombre(dto.prioridad()));
        return mapTriaje(triaje);
    }

    @Transactional(readOnly = true)
    public TriajeResponseDto obtenerTriaje(Long citaId) {
        flujo.obtener(citaId);
        return triajeRepository
            .findOneByCitaId(citaId)
            .map(FlujoClinicoServicio::mapTriaje)
            .orElseThrow(() -> new NoEncontradoException("No existe triaje para la cita " + citaId + "."));
    }

    public AtencionResponseDto iniciarAtencion(Long citaId, IniciarAtencionDto dto) {
        CitaMedica cita = flujo.obtener(citaId);
        validarMedicoAsignado(cita);

        if (atencionMedicaRepository.existsByCitaId(citaId)) {
            throw new ConflictoException("La cita ya tiene una atención registrada.");
        }
        if (cita.getEstado() != EstadoCita.EN_TRIAJE) {
            throw new ReglaNegocioException(
                "La atención empieza después del triaje (estado actual: " + Enumeraciones.nombre(cita.getEstado()) + ")."
            );
        }

        AtencionMedica atencion = atencionMedicaRepository.saveAndFlush(
            new AtencionMedica()
                .cita(cita)
                .fechaHoraInicio(Horas.instante(Horas.ahora()))
                .evolucion(Texto.limpiar(dto.evolucion()))
                .tratamiento(Texto.limpiar(dto.tratamiento()))
                .estado(EstadoAtencion.EN_CURSO)
        );

        flujo.cambiarEstado(cita, EstadoCita.EN_ATENCION, null);
        return mapAtencion(atencion);
    }

    public AtencionResponseDto actualizarAtencion(Long citaId, ActualizarAtencionDto dto) {
        AtencionMedica atencion = obtenerAtencionEnCurso(citaId);
        CitaMedica cita = atencion.getCita();
        String evolucion = Texto.limpiar(dto.evolucion());

        if (dto.estado() == EstadoAtencion.COMPLETADA) {
            List<AtencionDiagnostico> diagnosticos = atencionDiagnosticoRepository.findAllByAtencionIdOrderById(atencion.getId());
            if (diagnosticos.isEmpty()) {
                throw new ReglaNegocioException("Registre al menos un diagnóstico antes de completar la atención.");
            }
            if (diagnosticos.stream().filter(AtencionDiagnostico::getPrincipal).count() != 1) {
                throw new ReglaNegocioException("La atención debe tener exactamente un diagnóstico principal.");
            }
        }
        if (dto.estado() == EstadoAtencion.SUSPENDIDA && evolucion == null) {
            throw new ReglaNegocioException("Indique en la evolución el motivo de la suspensión.");
        }

        atencion.setEvolucion(evolucion);
        atencion.setTratamiento(Texto.limpiar(dto.tratamiento()));
        atencion.setEstado(dto.estado());
        if (dto.estado() != EstadoAtencion.EN_CURSO) {
            // La consulta terminó: completada o suspendida, la cita queda Finalizada.
            atencion.setFechaHoraFin(Horas.instante(Horas.ahora()));
            flujo.cambiarEstado(cita, EstadoCita.FINALIZADA, dto.estado() == EstadoAtencion.SUSPENDIDA ? "Atención suspendida" : null);
        }

        return mapAtencion(atencionMedicaRepository.saveAndFlush(atencion));
    }

    @Transactional(readOnly = true)
    public AtencionResponseDto obtenerAtencion(Long citaId) {
        flujo.obtener(citaId);
        return atencionMedicaRepository
            .findOneByCitaId(citaId)
            .map(this::mapAtencion)
            .orElseThrow(() -> new NoEncontradoException("No existe atención para la cita " + citaId + "."));
    }

    public AtencionDiagnosticoResponseDto agregarDiagnostico(Long citaId, CrearDiagnosticoDto dto) {
        AtencionMedica atencion = obtenerAtencionEnCurso(citaId);

        Cie10 cie10 = cie10Repository
            .findById(dto.cie10Id())
            .filter(Cie10::getActivo)
            .orElseThrow(() -> new ReglaNegocioException("El diagnóstico CIE-10 con ID " + dto.cie10Id() + " no existe o está inactivo."));
        if (atencionDiagnosticoRepository.existsByAtencionIdAndCie10Id(atencion.getId(), cie10.getId())) {
            throw new ConflictoException("El diagnóstico " + cie10.getCodigo() + " ya está registrado en esta atención.");
        }

        boolean esPrimero = !atencionDiagnosticoRepository.existsByAtencionId(atencion.getId());
        AtencionDiagnostico diagnostico = atencionDiagnosticoRepository.saveAndFlush(
            new AtencionDiagnostico()
                .atencion(atencion)
                .cie10(cie10)
                .principal(esPrimero || dto.principal())
                .observacion(Texto.limpiar(dto.observacion()))
        );

        if (diagnostico.getPrincipal()) {
            quitarOtrosPrincipales(atencion.getId(), diagnostico.getId());
        }
        return mapDiagnostico(diagnostico);
    }

    public AtencionDiagnosticoResponseDto marcarPrincipal(Long citaId, Long diagnosticoId) {
        AtencionMedica atencion = obtenerAtencionEnCurso(citaId);

        AtencionDiagnostico diagnostico = atencionDiagnosticoRepository
            .findById(diagnosticoId)
            .filter(d -> d.getAtencion().getId().equals(atencion.getId()))
            .orElseThrow(() ->
                new NoEncontradoException("La atención de la cita " + citaId + " no tiene el diagnóstico con ID " + diagnosticoId + ".")
            );

        if (!diagnostico.getPrincipal()) {
            diagnostico.setPrincipal(true);
            atencionDiagnosticoRepository.saveAndFlush(diagnostico);
            quitarOtrosPrincipales(atencion.getId(), diagnostico.getId());
        }
        return mapDiagnostico(diagnostico);
    }

    public RecetaDetalleResponseDto agregarReceta(Long citaId, CrearRecetaDetalleDto dto) {
        AtencionMedica atencion = obtenerAtencionEnCurso(citaId);

        RecetaDetalle receta = recetaDetalleRepository.saveAndFlush(
            new RecetaDetalle()
                .atencion(atencion)
                .medicamento(dto.medicamento().trim())
                .dosis(dto.dosis().trim())
                .frecuencia(dto.frecuencia().trim())
                .duracionDias(dto.duracionDias())
                .indicaciones(Texto.limpiar(dto.indicaciones()))
        );
        return mapReceta(receta);
    }

    private AtencionMedica obtenerAtencionEnCurso(Long citaId) {
        CitaMedica cita = flujo.obtener(citaId);
        validarMedicoAsignado(cita);

        AtencionMedica atencion = atencionMedicaRepository
            .findOneByCitaId(citaId)
            .orElseThrow(() -> new NoEncontradoException("No existe atención para la cita " + citaId + ". Iníciela primero."));
        if (atencion.getEstado() != EstadoAtencion.EN_CURSO) {
            throw new ReglaNegocioException("La atención ya está " + Enumeraciones.nombre(atencion.getEstado()) + " y no admite cambios.");
        }
        return atencion;
    }

    // El usuario de la sesión debe ser, a través de su Persona, el médico de la cita.
    private void validarMedicoAsignado(CitaMedica cita) {
        boolean asignado = SecurityUtils.getCurrentUserLogin()
            .flatMap(usuarioRepository::findOneWithToOneRelationshipsByUsername)
            .flatMap(usuario -> medicoRepository.findOneByPersonaId(usuario.getPersona().getId()))
            .filter(medico -> medico.getId().equals(cita.getMedico().getId()))
            .isPresent();
        if (!asignado) {
            throw new ProhibidoException("Solo el médico asignado a la cita puede registrar su atención.");
        }
    }

    private void quitarOtrosPrincipales(Long atencionId, Long principalId) {
        for (AtencionDiagnostico otro : atencionDiagnosticoRepository.findAllByAtencionIdOrderById(atencionId)) {
            if (!otro.getId().equals(principalId) && otro.getPrincipal()) {
                otro.setPrincipal(false);
                atencionDiagnosticoRepository.saveAndFlush(otro);
            }
        }
    }

    private static TriajeResponseDto mapTriaje(Triaje t) {
        return new TriajeResponseDto(
            t.getId(),
            t.getCita().getId(),
            Horas.local(t.getFechaHoraTriaje()),
            t.getSintomas(),
            t.getPresionArterial(),
            t.getFrecuenciaCardiaca(),
            t.getFrecuenciaRespiratoria(),
            t.getSaturacionOxigeno(),
            t.getTemperatura(),
            t.getPesoKg(),
            t.getTallaCm(),
            t.getPrioridad(),
            Auditoria.de(t)
        );
    }

    private AtencionResponseDto mapAtencion(AtencionMedica a) {
        return new AtencionResponseDto(
            a.getId(),
            a.getCita().getId(),
            Horas.local(a.getFechaHoraInicio()),
            Horas.local(a.getFechaHoraFin()),
            a.getEvolucion(),
            a.getTratamiento(),
            a.getEstado(),
            atencionDiagnosticoRepository
                .findAllByAtencionIdOrderById(a.getId())
                .stream()
                .map(FlujoClinicoServicio::mapDiagnostico)
                .toList(),
            recetaDetalleRepository.findAllByAtencionIdOrderById(a.getId()).stream().map(FlujoClinicoServicio::mapReceta).toList(),
            Auditoria.de(a)
        );
    }

    private static AtencionDiagnosticoResponseDto mapDiagnostico(AtencionDiagnostico d) {
        return new AtencionDiagnosticoResponseDto(
            d.getId(),
            d.getAtencion().getId(),
            d.getCie10().getId(),
            d.getCie10().getCodigo(),
            d.getCie10().getDescripcion(),
            d.getPrincipal(),
            d.getObservacion(),
            Auditoria.de(d)
        );
    }

    private static RecetaDetalleResponseDto mapReceta(RecetaDetalle r) {
        return new RecetaDetalleResponseDto(
            r.getId(),
            r.getAtencion().getId(),
            r.getMedicamento(),
            r.getDosis(),
            r.getFrecuencia(),
            r.getDuracionDias(),
            r.getIndicaciones(),
            Auditoria.de(r)
        );
    }
}
