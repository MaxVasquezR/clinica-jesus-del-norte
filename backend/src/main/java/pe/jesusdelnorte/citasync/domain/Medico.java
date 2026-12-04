package pe.jesusdelnorte.citasync.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

/**
 * Médico colegiado; puede atender más de una especialidad.
 */
@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "medico")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Medico implements Serializable, EntidadAuditable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(min = 3, max = 20)
    @Column(name = "codigo_colegiatura", length = 20, nullable = false, unique = true)
    private String codigoColegiatura;

    @Size(max = 30)
    @Column(name = "rne", length = 30)
    private String rne;

    @NotNull
    @Column(name = "activo", nullable = false)
    private Boolean activo;

    @CreatedDate
    @NotNull
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private Instant fechaCreacion;

    @CreatedBy
    @NotNull
    @Size(max = 50)
    @Column(name = "usuario_creacion", length = 50, nullable = false, updatable = false)
    private String usuarioCreacion;

    @LastModifiedDate
    @Column(name = "fecha_actualizacion")
    private Instant fechaActualizacion;

    @LastModifiedBy
    @Size(max = 50)
    @Column(name = "usuario_actualizacion", length = 50)
    private String usuarioActualizacion;

    @JsonIgnoreProperties(value = { "usuario", "paciente", "medico" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private Persona persona;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "medico")
    @JsonIgnoreProperties(value = { "medico", "especialidad" }, allowSetters = true)
    private Set<MedicoEspecialidad> especialidadAsignadas = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "medico")
    @JsonIgnoreProperties(value = { "medico" }, allowSetters = true)
    private Set<HorarioMedico> horarios = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Medico id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigoColegiatura() {
        return this.codigoColegiatura;
    }

    public Medico codigoColegiatura(String codigoColegiatura) {
        this.setCodigoColegiatura(codigoColegiatura);
        return this;
    }

    public void setCodigoColegiatura(String codigoColegiatura) {
        this.codigoColegiatura = codigoColegiatura;
    }

    public String getRne() {
        return this.rne;
    }

    public Medico rne(String rne) {
        this.setRne(rne);
        return this;
    }

    public void setRne(String rne) {
        this.rne = rne;
    }

    public Boolean getActivo() {
        return this.activo;
    }

    public Medico activo(Boolean activo) {
        this.setActivo(activo);
        return this;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public Medico fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return this.usuarioCreacion;
    }

    public Medico usuarioCreacion(String usuarioCreacion) {
        this.setUsuarioCreacion(usuarioCreacion);
        return this;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Instant getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public Medico fechaActualizacion(Instant fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getUsuarioActualizacion() {
        return this.usuarioActualizacion;
    }

    public Medico usuarioActualizacion(String usuarioActualizacion) {
        this.setUsuarioActualizacion(usuarioActualizacion);
        return this;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public Persona getPersona() {
        return this.persona;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }

    public Medico persona(Persona persona) {
        this.setPersona(persona);
        return this;
    }

    public Set<MedicoEspecialidad> getEspecialidadAsignadas() {
        return this.especialidadAsignadas;
    }

    public void setEspecialidadAsignadas(Set<MedicoEspecialidad> medicoEspecialidads) {
        if (this.especialidadAsignadas != null) {
            this.especialidadAsignadas.forEach(i -> i.setMedico(null));
        }
        if (medicoEspecialidads != null) {
            medicoEspecialidads.forEach(i -> i.setMedico(this));
        }
        this.especialidadAsignadas = medicoEspecialidads;
    }

    public Medico especialidadAsignadas(Set<MedicoEspecialidad> medicoEspecialidads) {
        this.setEspecialidadAsignadas(medicoEspecialidads);
        return this;
    }

    public Medico addEspecialidadAsignada(MedicoEspecialidad medicoEspecialidad) {
        this.especialidadAsignadas.add(medicoEspecialidad);
        medicoEspecialidad.setMedico(this);
        return this;
    }

    public Medico removeEspecialidadAsignada(MedicoEspecialidad medicoEspecialidad) {
        this.especialidadAsignadas.remove(medicoEspecialidad);
        medicoEspecialidad.setMedico(null);
        return this;
    }

    public Set<HorarioMedico> getHorarios() {
        return this.horarios;
    }

    public void setHorarios(Set<HorarioMedico> horarioMedicos) {
        if (this.horarios != null) {
            this.horarios.forEach(i -> i.setMedico(null));
        }
        if (horarioMedicos != null) {
            horarioMedicos.forEach(i -> i.setMedico(this));
        }
        this.horarios = horarioMedicos;
    }

    public Medico horarios(Set<HorarioMedico> horarioMedicos) {
        this.setHorarios(horarioMedicos);
        return this;
    }

    public Medico addHorario(HorarioMedico horarioMedico) {
        this.horarios.add(horarioMedico);
        horarioMedico.setMedico(this);
        return this;
    }

    public Medico removeHorario(HorarioMedico horarioMedico) {
        this.horarios.remove(horarioMedico);
        horarioMedico.setMedico(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Medico)) {
            return false;
        }
        return getId() != null && getId().equals(((Medico) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Medico{" +
            "id=" + getId() +
            ", codigoColegiatura='" + getCodigoColegiatura() + "'" +
            ", rne='" + getRne() + "'" +
            ", activo='" + getActivo() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", usuarioCreacion='" + getUsuarioCreacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", usuarioActualizacion='" + getUsuarioActualizacion() + "'" +
            "}";
    }
}
