package pe.jesusdelnorte.citasync.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

/**
 * Especialidad que atiende un médico.
 */
@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "medico_especialidad")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MedicoEspecialidad implements Serializable, EntidadAuditable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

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

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "persona", "especialidadAsignadas", "horarios" }, allowSetters = true)
    private Medico medico;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "medicoAsignados" }, allowSetters = true)
    private Especialidad especialidad;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public MedicoEspecialidad id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getActivo() {
        return this.activo;
    }

    public MedicoEspecialidad activo(Boolean activo) {
        this.setActivo(activo);
        return this;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public MedicoEspecialidad fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return this.usuarioCreacion;
    }

    public MedicoEspecialidad usuarioCreacion(String usuarioCreacion) {
        this.setUsuarioCreacion(usuarioCreacion);
        return this;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Instant getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public MedicoEspecialidad fechaActualizacion(Instant fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getUsuarioActualizacion() {
        return this.usuarioActualizacion;
    }

    public MedicoEspecialidad usuarioActualizacion(String usuarioActualizacion) {
        this.setUsuarioActualizacion(usuarioActualizacion);
        return this;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public Medico getMedico() {
        return this.medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public MedicoEspecialidad medico(Medico medico) {
        this.setMedico(medico);
        return this;
    }

    public Especialidad getEspecialidad() {
        return this.especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }

    public MedicoEspecialidad especialidad(Especialidad especialidad) {
        this.setEspecialidad(especialidad);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MedicoEspecialidad)) {
            return false;
        }
        return getId() != null && getId().equals(((MedicoEspecialidad) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MedicoEspecialidad{" +
            "id=" + getId() +
            ", activo='" + getActivo() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", usuarioCreacion='" + getUsuarioCreacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", usuarioActualizacion='" + getUsuarioActualizacion() + "'" +
            "}";
    }
}
