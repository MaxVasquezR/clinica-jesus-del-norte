package pe.jesusdelnorte.citasync.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link pe.jesusdelnorte.citasync.domain.CitaMedica} entity. This class is used
 * in {@link pe.jesusdelnorte.citasync.web.rest.CitaMedicaResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /cita-medicas?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CitaMedicaCriteria implements Serializable, Criteria {

    /**
     * Class for filtering EstadoCita
     */
    public static class EstadoCitaFilter extends Filter<EstadoCita> {

        public EstadoCitaFilter() {}

        public EstadoCitaFilter(EstadoCitaFilter filter) {
            super(filter);
        }

        @Override
        public EstadoCitaFilter copy() {
            return new EstadoCitaFilter(this);
        }
    }

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter codigoCita;

    private InstantFilter fechaHoraCita;

    private StringFilter motivoConsulta;

    private BigDecimalFilter precioConsulta;

    private EstadoCitaFilter estado;

    private InstantFilter fechaHoraLlegada;

    private StringFilter observacionCancelacion;

    private InstantFilter fechaCreacion;

    private StringFilter usuarioCreacion;

    private InstantFilter fechaActualizacion;

    private StringFilter usuarioActualizacion;

    private LongFilter historialCitaId;

    private LongFilter pagoId;

    private LongFilter pacienteId;

    private LongFilter medicoId;

    private LongFilter especialidadId;

    private LongFilter triajeId;

    private LongFilter atencionId;

    private Boolean distinct;

    public CitaMedicaCriteria() {}

    public CitaMedicaCriteria(CitaMedicaCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.codigoCita = other.optionalCodigoCita().map(StringFilter::copy).orElse(null);
        this.fechaHoraCita = other.optionalFechaHoraCita().map(InstantFilter::copy).orElse(null);
        this.motivoConsulta = other.optionalMotivoConsulta().map(StringFilter::copy).orElse(null);
        this.precioConsulta = other.optionalPrecioConsulta().map(BigDecimalFilter::copy).orElse(null);
        this.estado = other.optionalEstado().map(EstadoCitaFilter::copy).orElse(null);
        this.fechaHoraLlegada = other.optionalFechaHoraLlegada().map(InstantFilter::copy).orElse(null);
        this.observacionCancelacion = other.optionalObservacionCancelacion().map(StringFilter::copy).orElse(null);
        this.fechaCreacion = other.optionalFechaCreacion().map(InstantFilter::copy).orElse(null);
        this.usuarioCreacion = other.optionalUsuarioCreacion().map(StringFilter::copy).orElse(null);
        this.fechaActualizacion = other.optionalFechaActualizacion().map(InstantFilter::copy).orElse(null);
        this.usuarioActualizacion = other.optionalUsuarioActualizacion().map(StringFilter::copy).orElse(null);
        this.historialCitaId = other.optionalHistorialCitaId().map(LongFilter::copy).orElse(null);
        this.pagoId = other.optionalPagoId().map(LongFilter::copy).orElse(null);
        this.pacienteId = other.optionalPacienteId().map(LongFilter::copy).orElse(null);
        this.medicoId = other.optionalMedicoId().map(LongFilter::copy).orElse(null);
        this.especialidadId = other.optionalEspecialidadId().map(LongFilter::copy).orElse(null);
        this.triajeId = other.optionalTriajeId().map(LongFilter::copy).orElse(null);
        this.atencionId = other.optionalAtencionId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public CitaMedicaCriteria copy() {
        return new CitaMedicaCriteria(this);
    }

    public LongFilter getId() {
        return id;
    }

    public Optional<LongFilter> optionalId() {
        return Optional.ofNullable(id);
    }

    public LongFilter id() {
        if (id == null) {
            setId(new LongFilter());
        }
        return id;
    }

    public void setId(LongFilter id) {
        this.id = id;
    }

    public StringFilter getCodigoCita() {
        return codigoCita;
    }

    public Optional<StringFilter> optionalCodigoCita() {
        return Optional.ofNullable(codigoCita);
    }

    public StringFilter codigoCita() {
        if (codigoCita == null) {
            setCodigoCita(new StringFilter());
        }
        return codigoCita;
    }

    public void setCodigoCita(StringFilter codigoCita) {
        this.codigoCita = codigoCita;
    }

    public InstantFilter getFechaHoraCita() {
        return fechaHoraCita;
    }

    public Optional<InstantFilter> optionalFechaHoraCita() {
        return Optional.ofNullable(fechaHoraCita);
    }

    public InstantFilter fechaHoraCita() {
        if (fechaHoraCita == null) {
            setFechaHoraCita(new InstantFilter());
        }
        return fechaHoraCita;
    }

    public void setFechaHoraCita(InstantFilter fechaHoraCita) {
        this.fechaHoraCita = fechaHoraCita;
    }

    public StringFilter getMotivoConsulta() {
        return motivoConsulta;
    }

    public Optional<StringFilter> optionalMotivoConsulta() {
        return Optional.ofNullable(motivoConsulta);
    }

    public StringFilter motivoConsulta() {
        if (motivoConsulta == null) {
            setMotivoConsulta(new StringFilter());
        }
        return motivoConsulta;
    }

    public void setMotivoConsulta(StringFilter motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }

    public BigDecimalFilter getPrecioConsulta() {
        return precioConsulta;
    }

    public Optional<BigDecimalFilter> optionalPrecioConsulta() {
        return Optional.ofNullable(precioConsulta);
    }

    public BigDecimalFilter precioConsulta() {
        if (precioConsulta == null) {
            setPrecioConsulta(new BigDecimalFilter());
        }
        return precioConsulta;
    }

    public void setPrecioConsulta(BigDecimalFilter precioConsulta) {
        this.precioConsulta = precioConsulta;
    }

    public EstadoCitaFilter getEstado() {
        return estado;
    }

    public Optional<EstadoCitaFilter> optionalEstado() {
        return Optional.ofNullable(estado);
    }

    public EstadoCitaFilter estado() {
        if (estado == null) {
            setEstado(new EstadoCitaFilter());
        }
        return estado;
    }

    public void setEstado(EstadoCitaFilter estado) {
        this.estado = estado;
    }

    public InstantFilter getFechaHoraLlegada() {
        return fechaHoraLlegada;
    }

    public Optional<InstantFilter> optionalFechaHoraLlegada() {
        return Optional.ofNullable(fechaHoraLlegada);
    }

    public InstantFilter fechaHoraLlegada() {
        if (fechaHoraLlegada == null) {
            setFechaHoraLlegada(new InstantFilter());
        }
        return fechaHoraLlegada;
    }

    public void setFechaHoraLlegada(InstantFilter fechaHoraLlegada) {
        this.fechaHoraLlegada = fechaHoraLlegada;
    }

    public StringFilter getObservacionCancelacion() {
        return observacionCancelacion;
    }

    public Optional<StringFilter> optionalObservacionCancelacion() {
        return Optional.ofNullable(observacionCancelacion);
    }

    public StringFilter observacionCancelacion() {
        if (observacionCancelacion == null) {
            setObservacionCancelacion(new StringFilter());
        }
        return observacionCancelacion;
    }

    public void setObservacionCancelacion(StringFilter observacionCancelacion) {
        this.observacionCancelacion = observacionCancelacion;
    }

    public InstantFilter getFechaCreacion() {
        return fechaCreacion;
    }

    public Optional<InstantFilter> optionalFechaCreacion() {
        return Optional.ofNullable(fechaCreacion);
    }

    public InstantFilter fechaCreacion() {
        if (fechaCreacion == null) {
            setFechaCreacion(new InstantFilter());
        }
        return fechaCreacion;
    }

    public void setFechaCreacion(InstantFilter fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public StringFilter getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public Optional<StringFilter> optionalUsuarioCreacion() {
        return Optional.ofNullable(usuarioCreacion);
    }

    public StringFilter usuarioCreacion() {
        if (usuarioCreacion == null) {
            setUsuarioCreacion(new StringFilter());
        }
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(StringFilter usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public InstantFilter getFechaActualizacion() {
        return fechaActualizacion;
    }

    public Optional<InstantFilter> optionalFechaActualizacion() {
        return Optional.ofNullable(fechaActualizacion);
    }

    public InstantFilter fechaActualizacion() {
        if (fechaActualizacion == null) {
            setFechaActualizacion(new InstantFilter());
        }
        return fechaActualizacion;
    }

    public void setFechaActualizacion(InstantFilter fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public StringFilter getUsuarioActualizacion() {
        return usuarioActualizacion;
    }

    public Optional<StringFilter> optionalUsuarioActualizacion() {
        return Optional.ofNullable(usuarioActualizacion);
    }

    public StringFilter usuarioActualizacion() {
        if (usuarioActualizacion == null) {
            setUsuarioActualizacion(new StringFilter());
        }
        return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(StringFilter usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public LongFilter getHistorialCitaId() {
        return historialCitaId;
    }

    public Optional<LongFilter> optionalHistorialCitaId() {
        return Optional.ofNullable(historialCitaId);
    }

    public LongFilter historialCitaId() {
        if (historialCitaId == null) {
            setHistorialCitaId(new LongFilter());
        }
        return historialCitaId;
    }

    public void setHistorialCitaId(LongFilter historialCitaId) {
        this.historialCitaId = historialCitaId;
    }

    public LongFilter getPagoId() {
        return pagoId;
    }

    public Optional<LongFilter> optionalPagoId() {
        return Optional.ofNullable(pagoId);
    }

    public LongFilter pagoId() {
        if (pagoId == null) {
            setPagoId(new LongFilter());
        }
        return pagoId;
    }

    public void setPagoId(LongFilter pagoId) {
        this.pagoId = pagoId;
    }

    public LongFilter getPacienteId() {
        return pacienteId;
    }

    public Optional<LongFilter> optionalPacienteId() {
        return Optional.ofNullable(pacienteId);
    }

    public LongFilter pacienteId() {
        if (pacienteId == null) {
            setPacienteId(new LongFilter());
        }
        return pacienteId;
    }

    public void setPacienteId(LongFilter pacienteId) {
        this.pacienteId = pacienteId;
    }

    public LongFilter getMedicoId() {
        return medicoId;
    }

    public Optional<LongFilter> optionalMedicoId() {
        return Optional.ofNullable(medicoId);
    }

    public LongFilter medicoId() {
        if (medicoId == null) {
            setMedicoId(new LongFilter());
        }
        return medicoId;
    }

    public void setMedicoId(LongFilter medicoId) {
        this.medicoId = medicoId;
    }

    public LongFilter getEspecialidadId() {
        return especialidadId;
    }

    public Optional<LongFilter> optionalEspecialidadId() {
        return Optional.ofNullable(especialidadId);
    }

    public LongFilter especialidadId() {
        if (especialidadId == null) {
            setEspecialidadId(new LongFilter());
        }
        return especialidadId;
    }

    public void setEspecialidadId(LongFilter especialidadId) {
        this.especialidadId = especialidadId;
    }

    public LongFilter getTriajeId() {
        return triajeId;
    }

    public Optional<LongFilter> optionalTriajeId() {
        return Optional.ofNullable(triajeId);
    }

    public LongFilter triajeId() {
        if (triajeId == null) {
            setTriajeId(new LongFilter());
        }
        return triajeId;
    }

    public void setTriajeId(LongFilter triajeId) {
        this.triajeId = triajeId;
    }

    public LongFilter getAtencionId() {
        return atencionId;
    }

    public Optional<LongFilter> optionalAtencionId() {
        return Optional.ofNullable(atencionId);
    }

    public LongFilter atencionId() {
        if (atencionId == null) {
            setAtencionId(new LongFilter());
        }
        return atencionId;
    }

    public void setAtencionId(LongFilter atencionId) {
        this.atencionId = atencionId;
    }

    public Boolean getDistinct() {
        return distinct;
    }

    public Optional<Boolean> optionalDistinct() {
        return Optional.ofNullable(distinct);
    }

    public Boolean distinct() {
        if (distinct == null) {
            setDistinct(true);
        }
        return distinct;
    }

    public void setDistinct(Boolean distinct) {
        this.distinct = distinct;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final CitaMedicaCriteria that = (CitaMedicaCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(codigoCita, that.codigoCita) &&
            Objects.equals(fechaHoraCita, that.fechaHoraCita) &&
            Objects.equals(motivoConsulta, that.motivoConsulta) &&
            Objects.equals(precioConsulta, that.precioConsulta) &&
            Objects.equals(estado, that.estado) &&
            Objects.equals(fechaHoraLlegada, that.fechaHoraLlegada) &&
            Objects.equals(observacionCancelacion, that.observacionCancelacion) &&
            Objects.equals(fechaCreacion, that.fechaCreacion) &&
            Objects.equals(usuarioCreacion, that.usuarioCreacion) &&
            Objects.equals(fechaActualizacion, that.fechaActualizacion) &&
            Objects.equals(usuarioActualizacion, that.usuarioActualizacion) &&
            Objects.equals(historialCitaId, that.historialCitaId) &&
            Objects.equals(pagoId, that.pagoId) &&
            Objects.equals(pacienteId, that.pacienteId) &&
            Objects.equals(medicoId, that.medicoId) &&
            Objects.equals(especialidadId, that.especialidadId) &&
            Objects.equals(triajeId, that.triajeId) &&
            Objects.equals(atencionId, that.atencionId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            codigoCita,
            fechaHoraCita,
            motivoConsulta,
            precioConsulta,
            estado,
            fechaHoraLlegada,
            observacionCancelacion,
            fechaCreacion,
            usuarioCreacion,
            fechaActualizacion,
            usuarioActualizacion,
            historialCitaId,
            pagoId,
            pacienteId,
            medicoId,
            especialidadId,
            triajeId,
            atencionId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CitaMedicaCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCodigoCita().map(f -> "codigoCita=" + f + ", ").orElse("") +
            optionalFechaHoraCita().map(f -> "fechaHoraCita=" + f + ", ").orElse("") +
            optionalMotivoConsulta().map(f -> "motivoConsulta=" + f + ", ").orElse("") +
            optionalPrecioConsulta().map(f -> "precioConsulta=" + f + ", ").orElse("") +
            optionalEstado().map(f -> "estado=" + f + ", ").orElse("") +
            optionalFechaHoraLlegada().map(f -> "fechaHoraLlegada=" + f + ", ").orElse("") +
            optionalObservacionCancelacion().map(f -> "observacionCancelacion=" + f + ", ").orElse("") +
            optionalFechaCreacion().map(f -> "fechaCreacion=" + f + ", ").orElse("") +
            optionalUsuarioCreacion().map(f -> "usuarioCreacion=" + f + ", ").orElse("") +
            optionalFechaActualizacion().map(f -> "fechaActualizacion=" + f + ", ").orElse("") +
            optionalUsuarioActualizacion().map(f -> "usuarioActualizacion=" + f + ", ").orElse("") +
            optionalHistorialCitaId().map(f -> "historialCitaId=" + f + ", ").orElse("") +
            optionalPagoId().map(f -> "pagoId=" + f + ", ").orElse("") +
            optionalPacienteId().map(f -> "pacienteId=" + f + ", ").orElse("") +
            optionalMedicoId().map(f -> "medicoId=" + f + ", ").orElse("") +
            optionalEspecialidadId().map(f -> "especialidadId=" + f + ", ").orElse("") +
            optionalTriajeId().map(f -> "triajeId=" + f + ", ").orElse("") +
            optionalAtencionId().map(f -> "atencionId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
