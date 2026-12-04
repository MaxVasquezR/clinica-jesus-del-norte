package pe.jesusdelnorte.citasync.service.criteria;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import org.springdoc.core.annotations.ParameterObject;
import tech.jhipster.service.Criteria;
import tech.jhipster.service.filter.*;

/**
 * Criteria class for the {@link pe.jesusdelnorte.citasync.domain.Medico} entity. This class is used
 * in {@link pe.jesusdelnorte.citasync.web.rest.MedicoResource} to receive all the possible filtering options from
 * the Http GET request parameters.
 * For example the following could be a valid request:
 * {@code /medicos?id.greaterThan=5&attr1.contains=something&attr2.specified=false}
 * As Spring is unable to properly convert the types, unless specific {@link Filter} class are used, we need to use
 * fix type specific filters.
 */
@ParameterObject
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MedicoCriteria implements Serializable, Criteria {

    @Serial
    private static final long serialVersionUID = 1L;

    private LongFilter id;

    private StringFilter codigoColegiatura;

    private StringFilter rne;

    private BooleanFilter activo;

    private InstantFilter fechaCreacion;

    private StringFilter usuarioCreacion;

    private InstantFilter fechaActualizacion;

    private StringFilter usuarioActualizacion;

    private LongFilter personaId;

    private LongFilter especialidadAsignadaId;

    private LongFilter horarioId;

    private Boolean distinct;

    public MedicoCriteria() {}

    public MedicoCriteria(MedicoCriteria other) {
        this.id = other.optionalId().map(LongFilter::copy).orElse(null);
        this.codigoColegiatura = other.optionalCodigoColegiatura().map(StringFilter::copy).orElse(null);
        this.rne = other.optionalRne().map(StringFilter::copy).orElse(null);
        this.activo = other.optionalActivo().map(BooleanFilter::copy).orElse(null);
        this.fechaCreacion = other.optionalFechaCreacion().map(InstantFilter::copy).orElse(null);
        this.usuarioCreacion = other.optionalUsuarioCreacion().map(StringFilter::copy).orElse(null);
        this.fechaActualizacion = other.optionalFechaActualizacion().map(InstantFilter::copy).orElse(null);
        this.usuarioActualizacion = other.optionalUsuarioActualizacion().map(StringFilter::copy).orElse(null);
        this.personaId = other.optionalPersonaId().map(LongFilter::copy).orElse(null);
        this.especialidadAsignadaId = other.optionalEspecialidadAsignadaId().map(LongFilter::copy).orElse(null);
        this.horarioId = other.optionalHorarioId().map(LongFilter::copy).orElse(null);
        this.distinct = other.distinct;
    }

    @Override
    public MedicoCriteria copy() {
        return new MedicoCriteria(this);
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

    public StringFilter getCodigoColegiatura() {
        return codigoColegiatura;
    }

    public Optional<StringFilter> optionalCodigoColegiatura() {
        return Optional.ofNullable(codigoColegiatura);
    }

    public StringFilter codigoColegiatura() {
        if (codigoColegiatura == null) {
            setCodigoColegiatura(new StringFilter());
        }
        return codigoColegiatura;
    }

    public void setCodigoColegiatura(StringFilter codigoColegiatura) {
        this.codigoColegiatura = codigoColegiatura;
    }

    public StringFilter getRne() {
        return rne;
    }

    public Optional<StringFilter> optionalRne() {
        return Optional.ofNullable(rne);
    }

    public StringFilter rne() {
        if (rne == null) {
            setRne(new StringFilter());
        }
        return rne;
    }

    public void setRne(StringFilter rne) {
        this.rne = rne;
    }

    public BooleanFilter getActivo() {
        return activo;
    }

    public Optional<BooleanFilter> optionalActivo() {
        return Optional.ofNullable(activo);
    }

    public BooleanFilter activo() {
        if (activo == null) {
            setActivo(new BooleanFilter());
        }
        return activo;
    }

    public void setActivo(BooleanFilter activo) {
        this.activo = activo;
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

    public LongFilter getPersonaId() {
        return personaId;
    }

    public Optional<LongFilter> optionalPersonaId() {
        return Optional.ofNullable(personaId);
    }

    public LongFilter personaId() {
        if (personaId == null) {
            setPersonaId(new LongFilter());
        }
        return personaId;
    }

    public void setPersonaId(LongFilter personaId) {
        this.personaId = personaId;
    }

    public LongFilter getEspecialidadAsignadaId() {
        return especialidadAsignadaId;
    }

    public Optional<LongFilter> optionalEspecialidadAsignadaId() {
        return Optional.ofNullable(especialidadAsignadaId);
    }

    public LongFilter especialidadAsignadaId() {
        if (especialidadAsignadaId == null) {
            setEspecialidadAsignadaId(new LongFilter());
        }
        return especialidadAsignadaId;
    }

    public void setEspecialidadAsignadaId(LongFilter especialidadAsignadaId) {
        this.especialidadAsignadaId = especialidadAsignadaId;
    }

    public LongFilter getHorarioId() {
        return horarioId;
    }

    public Optional<LongFilter> optionalHorarioId() {
        return Optional.ofNullable(horarioId);
    }

    public LongFilter horarioId() {
        if (horarioId == null) {
            setHorarioId(new LongFilter());
        }
        return horarioId;
    }

    public void setHorarioId(LongFilter horarioId) {
        this.horarioId = horarioId;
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
        final MedicoCriteria that = (MedicoCriteria) o;
        return (
            Objects.equals(id, that.id) &&
            Objects.equals(codigoColegiatura, that.codigoColegiatura) &&
            Objects.equals(rne, that.rne) &&
            Objects.equals(activo, that.activo) &&
            Objects.equals(fechaCreacion, that.fechaCreacion) &&
            Objects.equals(usuarioCreacion, that.usuarioCreacion) &&
            Objects.equals(fechaActualizacion, that.fechaActualizacion) &&
            Objects.equals(usuarioActualizacion, that.usuarioActualizacion) &&
            Objects.equals(personaId, that.personaId) &&
            Objects.equals(especialidadAsignadaId, that.especialidadAsignadaId) &&
            Objects.equals(horarioId, that.horarioId) &&
            Objects.equals(distinct, that.distinct)
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            id,
            codigoColegiatura,
            rne,
            activo,
            fechaCreacion,
            usuarioCreacion,
            fechaActualizacion,
            usuarioActualizacion,
            personaId,
            especialidadAsignadaId,
            horarioId,
            distinct
        );
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MedicoCriteria{" +
            optionalId().map(f -> "id=" + f + ", ").orElse("") +
            optionalCodigoColegiatura().map(f -> "codigoColegiatura=" + f + ", ").orElse("") +
            optionalRne().map(f -> "rne=" + f + ", ").orElse("") +
            optionalActivo().map(f -> "activo=" + f + ", ").orElse("") +
            optionalFechaCreacion().map(f -> "fechaCreacion=" + f + ", ").orElse("") +
            optionalUsuarioCreacion().map(f -> "usuarioCreacion=" + f + ", ").orElse("") +
            optionalFechaActualizacion().map(f -> "fechaActualizacion=" + f + ", ").orElse("") +
            optionalUsuarioActualizacion().map(f -> "usuarioActualizacion=" + f + ", ").orElse("") +
            optionalPersonaId().map(f -> "personaId=" + f + ", ").orElse("") +
            optionalEspecialidadAsignadaId().map(f -> "especialidadAsignadaId=" + f + ", ").orElse("") +
            optionalHorarioId().map(f -> "horarioId=" + f + ", ").orElse("") +
            optionalDistinct().map(f -> "distinct=" + f + ", ").orElse("") +
        "}";
    }
}
