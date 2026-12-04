package pe.jesusdelnorte.citasync.service.clinica;

import static pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita.*;

import java.util.EnumSet;
import java.util.Map;
import java.util.Set;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pe.jesusdelnorte.citasync.domain.CitaMedica;
import pe.jesusdelnorte.citasync.domain.HistorialCita;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;
import pe.jesusdelnorte.citasync.repository.CitaMedicaRepository;
import pe.jesusdelnorte.citasync.repository.HistorialCitaRepository;
import pe.jesusdelnorte.citasync.service.clinica.error.NoEncontradoException;
import pe.jesusdelnorte.citasync.service.clinica.error.ReglaNegocioException;

/**
 * Reglas compartidas del estado de una cita. Todo cambio de estado deja una fila en HistorialCita.
 */
@Component
@Transactional
public class CitaFlujo {

    private static final Map<EstadoCita, Set<EstadoCita>> TRANSICIONES_PERMITIDAS = Map.of(
        SOLICITADA,
        EnumSet.of(CONFIRMADA, CANCELADA),
        CONFIRMADA,
        EnumSet.of(EN_TRIAJE, CANCELADA, NO_ASISTIO),
        EN_TRIAJE,
        EnumSet.of(EN_ATENCION, CANCELADA),
        EN_ATENCION,
        EnumSet.of(FINALIZADA, CANCELADA),
        FINALIZADA,
        EnumSet.noneOf(EstadoCita.class),
        CANCELADA,
        EnumSet.noneOf(EstadoCita.class),
        NO_ASISTIO,
        EnumSet.noneOf(EstadoCita.class)
    );

    private final CitaMedicaRepository citaMedicaRepository;
    private final HistorialCitaRepository historialCitaRepository;

    public CitaFlujo(CitaMedicaRepository citaMedicaRepository, HistorialCitaRepository historialCitaRepository) {
        this.citaMedicaRepository = citaMedicaRepository;
        this.historialCitaRepository = historialCitaRepository;
    }

    public CitaMedica obtener(Long id) {
        return citaMedicaRepository.findById(id).orElseThrow(() -> new NoEncontradoException("No se encontró la cita con ID " + id + "."));
    }

    public CitaMedica registrar(CitaMedica cita) {
        citaMedicaRepository.saveAndFlush(cita);
        historialCitaRepository.saveAndFlush(
            new HistorialCita().cita(cita).estadoNuevo(cita.getEstado()).observacion("Reserva de la cita")
        );
        return cita;
    }

    public void cambiarEstado(CitaMedica cita, EstadoCita nuevoEstado, String observacion) {
        if (!TRANSICIONES_PERMITIDAS.get(cita.getEstado()).contains(nuevoEstado)) {
            throw new ReglaNegocioException(
                "No se permite la transición de " + Enumeraciones.nombre(cita.getEstado()) + " a " + Enumeraciones.nombre(nuevoEstado) + "."
            );
        }

        String texto = Texto.limpiar(observacion);
        if (nuevoEstado == CANCELADA) {
            if (texto == null) {
                throw new ReglaNegocioException("La observación de cancelación es obligatoria.");
            }
            cita.setObservacionCancelacion(texto);
        }

        EstadoCita anterior = cita.getEstado();
        cita.setEstado(nuevoEstado);
        citaMedicaRepository.saveAndFlush(cita);
        historialCitaRepository.saveAndFlush(
            new HistorialCita().cita(cita).estadoAnterior(anterior).estadoNuevo(nuevoEstado).observacion(texto)
        );
    }
}
