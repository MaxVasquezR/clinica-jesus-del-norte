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
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoAtencion;

/**
 * Atención médica de una cita: la historia clínica es el conjunto de atenciones del paciente.
 */
@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "atencion_medica")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AtencionMedica implements Serializable, EntidadAuditable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fecha_hora_inicio", nullable = false)
    private Instant fechaHoraInicio;

    @Column(name = "fecha_hora_fin")
    private Instant fechaHoraFin;

    @Size(max = 1000)
    @Column(name = "evolucion", length = 1000)
    private String evolucion;

    @Size(max = 1000)
    @Column(name = "tratamiento", length = 1000)
    private String tratamiento;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoAtencion estado;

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

    @JsonIgnoreProperties(
        value = { "historialCitas", "pagos", "paciente", "medico", "especialidad", "triaje", "atencion" },
        allowSetters = true
    )
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private CitaMedica cita;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "atencion")
    @JsonIgnoreProperties(value = { "cie10", "atencion" }, allowSetters = true)
    private Set<AtencionDiagnostico> diagnosticos = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "atencion")
    @JsonIgnoreProperties(value = { "atencion" }, allowSetters = true)
    private Set<RecetaDetalle> recetaDetalles = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public AtencionMedica id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFechaHoraInicio() {
        return this.fechaHoraInicio;
    }

    public AtencionMedica fechaHoraInicio(Instant fechaHoraInicio) {
        this.setFechaHoraInicio(fechaHoraInicio);
        return this;
    }

    public void setFechaHoraInicio(Instant fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public Instant getFechaHoraFin() {
        return this.fechaHoraFin;
    }

    public AtencionMedica fechaHoraFin(Instant fechaHoraFin) {
        this.setFechaHoraFin(fechaHoraFin);
        return this;
    }

    public void setFechaHoraFin(Instant fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public String getEvolucion() {
        return this.evolucion;
    }

    public AtencionMedica evolucion(String evolucion) {
        this.setEvolucion(evolucion);
        return this;
    }

    public void setEvolucion(String evolucion) {
        this.evolucion = evolucion;
    }

    public String getTratamiento() {
        return this.tratamiento;
    }

    public AtencionMedica tratamiento(String tratamiento) {
        this.setTratamiento(tratamiento);
        return this;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public EstadoAtencion getEstado() {
        return this.estado;
    }

    public AtencionMedica estado(EstadoAtencion estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(EstadoAtencion estado) {
        this.estado = estado;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public AtencionMedica fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return this.usuarioCreacion;
    }

    public AtencionMedica usuarioCreacion(String usuarioCreacion) {
        this.setUsuarioCreacion(usuarioCreacion);
        return this;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Instant getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public AtencionMedica fechaActualizacion(Instant fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getUsuarioActualizacion() {
        return this.usuarioActualizacion;
    }

    public AtencionMedica usuarioActualizacion(String usuarioActualizacion) {
        this.setUsuarioActualizacion(usuarioActualizacion);
        return this;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public CitaMedica getCita() {
        return this.cita;
    }

    public void setCita(CitaMedica citaMedica) {
        this.cita = citaMedica;
    }

    public AtencionMedica cita(CitaMedica citaMedica) {
        this.setCita(citaMedica);
        return this;
    }

    public Set<AtencionDiagnostico> getDiagnosticos() {
        return this.diagnosticos;
    }

    public void setDiagnosticos(Set<AtencionDiagnostico> atencionDiagnosticos) {
        if (this.diagnosticos != null) {
            this.diagnosticos.forEach(i -> i.setAtencion(null));
        }
        if (atencionDiagnosticos != null) {
            atencionDiagnosticos.forEach(i -> i.setAtencion(this));
        }
        this.diagnosticos = atencionDiagnosticos;
    }

    public AtencionMedica diagnosticos(Set<AtencionDiagnostico> atencionDiagnosticos) {
        this.setDiagnosticos(atencionDiagnosticos);
        return this;
    }

    public AtencionMedica addDiagnostico(AtencionDiagnostico atencionDiagnostico) {
        this.diagnosticos.add(atencionDiagnostico);
        atencionDiagnostico.setAtencion(this);
        return this;
    }

    public AtencionMedica removeDiagnostico(AtencionDiagnostico atencionDiagnostico) {
        this.diagnosticos.remove(atencionDiagnostico);
        atencionDiagnostico.setAtencion(null);
        return this;
    }

    public Set<RecetaDetalle> getRecetaDetalles() {
        return this.recetaDetalles;
    }

    public void setRecetaDetalles(Set<RecetaDetalle> recetaDetalles) {
        if (this.recetaDetalles != null) {
            this.recetaDetalles.forEach(i -> i.setAtencion(null));
        }
        if (recetaDetalles != null) {
            recetaDetalles.forEach(i -> i.setAtencion(this));
        }
        this.recetaDetalles = recetaDetalles;
    }

    public AtencionMedica recetaDetalles(Set<RecetaDetalle> recetaDetalles) {
        this.setRecetaDetalles(recetaDetalles);
        return this;
    }

    public AtencionMedica addRecetaDetalle(RecetaDetalle recetaDetalle) {
        this.recetaDetalles.add(recetaDetalle);
        recetaDetalle.setAtencion(this);
        return this;
    }

    public AtencionMedica removeRecetaDetalle(RecetaDetalle recetaDetalle) {
        this.recetaDetalles.remove(recetaDetalle);
        recetaDetalle.setAtencion(null);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AtencionMedica)) {
            return false;
        }
        return getId() != null && getId().equals(((AtencionMedica) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AtencionMedica{" +
            "id=" + getId() +
            ", fechaHoraInicio='" + getFechaHoraInicio() + "'" +
            ", fechaHoraFin='" + getFechaHoraFin() + "'" +
            ", evolucion='" + getEvolucion() + "'" +
            ", tratamiento='" + getTratamiento() + "'" +
            ", estado='" + getEstado() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", usuarioCreacion='" + getUsuarioCreacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", usuarioActualizacion='" + getUsuarioActualizacion() + "'" +
            "}";
    }
}
