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
 * Diagnóstico CIE-10 registrado en una atención.
 */
@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "atencion_diagnostico")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AtencionDiagnostico implements Serializable, EntidadAuditable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "principal", nullable = false)
    private Boolean principal;

    @Size(max = 500)
    @Column(name = "observacion", length = 500)
    private String observacion;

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
    private Cie10 cie10;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "cita", "diagnosticos", "recetaDetalles" }, allowSetters = true)
    private AtencionMedica atencion;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public AtencionDiagnostico id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getPrincipal() {
        return this.principal;
    }

    public AtencionDiagnostico principal(Boolean principal) {
        this.setPrincipal(principal);
        return this;
    }

    public void setPrincipal(Boolean principal) {
        this.principal = principal;
    }

    public String getObservacion() {
        return this.observacion;
    }

    public AtencionDiagnostico observacion(String observacion) {
        this.setObservacion(observacion);
        return this;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public AtencionDiagnostico fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return this.usuarioCreacion;
    }

    public AtencionDiagnostico usuarioCreacion(String usuarioCreacion) {
        this.setUsuarioCreacion(usuarioCreacion);
        return this;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Instant getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public AtencionDiagnostico fechaActualizacion(Instant fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getUsuarioActualizacion() {
        return this.usuarioActualizacion;
    }

    public AtencionDiagnostico usuarioActualizacion(String usuarioActualizacion) {
        this.setUsuarioActualizacion(usuarioActualizacion);
        return this;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public Cie10 getCie10() {
        return this.cie10;
    }

    public void setCie10(Cie10 cie10) {
        this.cie10 = cie10;
    }

    public AtencionDiagnostico cie10(Cie10 cie10) {
        this.setCie10(cie10);
        return this;
    }

    public AtencionMedica getAtencion() {
        return this.atencion;
    }

    public void setAtencion(AtencionMedica atencionMedica) {
        this.atencion = atencionMedica;
    }

    public AtencionDiagnostico atencion(AtencionMedica atencionMedica) {
        this.setAtencion(atencionMedica);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AtencionDiagnostico)) {
            return false;
        }
        return getId() != null && getId().equals(((AtencionDiagnostico) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AtencionDiagnostico{" +
            "id=" + getId() +
            ", principal='" + getPrincipal() + "'" +
            ", observacion='" + getObservacion() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", usuarioCreacion='" + getUsuarioCreacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", usuarioActualizacion='" + getUsuarioActualizacion() + "'" +
            "}";
    }
}
