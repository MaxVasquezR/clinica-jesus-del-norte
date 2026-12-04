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
 * Medicamento recetado en una atención.
 */
@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "receta_detalle")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecetaDetalle implements Serializable, EntidadAuditable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 150)
    @Column(name = "medicamento", length = 150, nullable = false)
    private String medicamento;

    @NotNull
    @Size(max = 50)
    @Column(name = "dosis", length = 50, nullable = false)
    private String dosis;

    @NotNull
    @Size(max = 50)
    @Column(name = "frecuencia", length = 50, nullable = false)
    private String frecuencia;

    @NotNull
    @Min(value = 1)
    @Max(value = 365)
    @Column(name = "duracion_dias", nullable = false)
    private Integer duracionDias;

    @Size(max = 500)
    @Column(name = "indicaciones", length = 500)
    private String indicaciones;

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
    @JsonIgnoreProperties(value = { "cita", "diagnosticos", "recetaDetalles" }, allowSetters = true)
    private AtencionMedica atencion;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public RecetaDetalle id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMedicamento() {
        return this.medicamento;
    }

    public RecetaDetalle medicamento(String medicamento) {
        this.setMedicamento(medicamento);
        return this;
    }

    public void setMedicamento(String medicamento) {
        this.medicamento = medicamento;
    }

    public String getDosis() {
        return this.dosis;
    }

    public RecetaDetalle dosis(String dosis) {
        this.setDosis(dosis);
        return this;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }

    public String getFrecuencia() {
        return this.frecuencia;
    }

    public RecetaDetalle frecuencia(String frecuencia) {
        this.setFrecuencia(frecuencia);
        return this;
    }

    public void setFrecuencia(String frecuencia) {
        this.frecuencia = frecuencia;
    }

    public Integer getDuracionDias() {
        return this.duracionDias;
    }

    public RecetaDetalle duracionDias(Integer duracionDias) {
        this.setDuracionDias(duracionDias);
        return this;
    }

    public void setDuracionDias(Integer duracionDias) {
        this.duracionDias = duracionDias;
    }

    public String getIndicaciones() {
        return this.indicaciones;
    }

    public RecetaDetalle indicaciones(String indicaciones) {
        this.setIndicaciones(indicaciones);
        return this;
    }

    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public RecetaDetalle fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return this.usuarioCreacion;
    }

    public RecetaDetalle usuarioCreacion(String usuarioCreacion) {
        this.setUsuarioCreacion(usuarioCreacion);
        return this;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Instant getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public RecetaDetalle fechaActualizacion(Instant fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getUsuarioActualizacion() {
        return this.usuarioActualizacion;
    }

    public RecetaDetalle usuarioActualizacion(String usuarioActualizacion) {
        this.setUsuarioActualizacion(usuarioActualizacion);
        return this;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public AtencionMedica getAtencion() {
        return this.atencion;
    }

    public void setAtencion(AtencionMedica atencionMedica) {
        this.atencion = atencionMedica;
    }

    public RecetaDetalle atencion(AtencionMedica atencionMedica) {
        this.setAtencion(atencionMedica);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RecetaDetalle)) {
            return false;
        }
        return getId() != null && getId().equals(((RecetaDetalle) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecetaDetalle{" +
            "id=" + getId() +
            ", medicamento='" + getMedicamento() + "'" +
            ", dosis='" + getDosis() + "'" +
            ", frecuencia='" + getFrecuencia() + "'" +
            ", duracionDias=" + getDuracionDias() +
            ", indicaciones='" + getIndicaciones() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", usuarioCreacion='" + getUsuarioCreacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", usuarioActualizacion='" + getUsuarioActualizacion() + "'" +
            "}";
    }
}
