package pe.jesusdelnorte.citasync.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import pe.jesusdelnorte.citasync.domain.enumeration.PrioridadTriaje;

/**
 * Registro de triaje de una cita.
 */
@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "triaje")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Triaje implements Serializable, EntidadAuditable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fecha_hora_triaje", nullable = false)
    private Instant fechaHoraTriaje;

    @Size(max = 500)
    @Column(name = "sintomas", length = 500)
    private String sintomas;

    @Size(max = 20)
    @Pattern(regexp = "^[0-9]{2,3}[/][0-9]{2,3}$")
    @Column(name = "presion_arterial", length = 20)
    private String presionArterial;

    @Min(value = 30)
    @Max(value = 250)
    @Column(name = "frecuencia_cardiaca")
    private Integer frecuenciaCardiaca;

    @Min(value = 5)
    @Max(value = 70)
    @Column(name = "frecuencia_respiratoria")
    private Integer frecuenciaRespiratoria;

    @Min(value = 0)
    @Max(value = 100)
    @Column(name = "saturacion_oxigeno")
    private Integer saturacionOxigeno;

    @DecimalMin(value = "30")
    @DecimalMax(value = "45")
    @Column(name = "temperatura", precision = 21, scale = 2)
    private BigDecimal temperatura;

    @DecimalMin(value = "1")
    @DecimalMax(value = "300")
    @Column(name = "peso_kg", precision = 21, scale = 2)
    private BigDecimal pesoKg;

    @DecimalMin(value = "30")
    @DecimalMax(value = "250")
    @Column(name = "talla_cm", precision = 21, scale = 2)
    private BigDecimal tallaCm;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "prioridad", nullable = false)
    private PrioridadTriaje prioridad;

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

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Triaje id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFechaHoraTriaje() {
        return this.fechaHoraTriaje;
    }

    public Triaje fechaHoraTriaje(Instant fechaHoraTriaje) {
        this.setFechaHoraTriaje(fechaHoraTriaje);
        return this;
    }

    public void setFechaHoraTriaje(Instant fechaHoraTriaje) {
        this.fechaHoraTriaje = fechaHoraTriaje;
    }

    public String getSintomas() {
        return this.sintomas;
    }

    public Triaje sintomas(String sintomas) {
        this.setSintomas(sintomas);
        return this;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public String getPresionArterial() {
        return this.presionArterial;
    }

    public Triaje presionArterial(String presionArterial) {
        this.setPresionArterial(presionArterial);
        return this;
    }

    public void setPresionArterial(String presionArterial) {
        this.presionArterial = presionArterial;
    }

    public Integer getFrecuenciaCardiaca() {
        return this.frecuenciaCardiaca;
    }

    public Triaje frecuenciaCardiaca(Integer frecuenciaCardiaca) {
        this.setFrecuenciaCardiaca(frecuenciaCardiaca);
        return this;
    }

    public void setFrecuenciaCardiaca(Integer frecuenciaCardiaca) {
        this.frecuenciaCardiaca = frecuenciaCardiaca;
    }

    public Integer getFrecuenciaRespiratoria() {
        return this.frecuenciaRespiratoria;
    }

    public Triaje frecuenciaRespiratoria(Integer frecuenciaRespiratoria) {
        this.setFrecuenciaRespiratoria(frecuenciaRespiratoria);
        return this;
    }

    public void setFrecuenciaRespiratoria(Integer frecuenciaRespiratoria) {
        this.frecuenciaRespiratoria = frecuenciaRespiratoria;
    }

    public Integer getSaturacionOxigeno() {
        return this.saturacionOxigeno;
    }

    public Triaje saturacionOxigeno(Integer saturacionOxigeno) {
        this.setSaturacionOxigeno(saturacionOxigeno);
        return this;
    }

    public void setSaturacionOxigeno(Integer saturacionOxigeno) {
        this.saturacionOxigeno = saturacionOxigeno;
    }

    public BigDecimal getTemperatura() {
        return this.temperatura;
    }

    public Triaje temperatura(BigDecimal temperatura) {
        this.setTemperatura(temperatura);
        return this;
    }

    public void setTemperatura(BigDecimal temperatura) {
        this.temperatura = temperatura;
    }

    public BigDecimal getPesoKg() {
        return this.pesoKg;
    }

    public Triaje pesoKg(BigDecimal pesoKg) {
        this.setPesoKg(pesoKg);
        return this;
    }

    public void setPesoKg(BigDecimal pesoKg) {
        this.pesoKg = pesoKg;
    }

    public BigDecimal getTallaCm() {
        return this.tallaCm;
    }

    public Triaje tallaCm(BigDecimal tallaCm) {
        this.setTallaCm(tallaCm);
        return this;
    }

    public void setTallaCm(BigDecimal tallaCm) {
        this.tallaCm = tallaCm;
    }

    public PrioridadTriaje getPrioridad() {
        return this.prioridad;
    }

    public Triaje prioridad(PrioridadTriaje prioridad) {
        this.setPrioridad(prioridad);
        return this;
    }

    public void setPrioridad(PrioridadTriaje prioridad) {
        this.prioridad = prioridad;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public Triaje fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return this.usuarioCreacion;
    }

    public Triaje usuarioCreacion(String usuarioCreacion) {
        this.setUsuarioCreacion(usuarioCreacion);
        return this;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Instant getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public Triaje fechaActualizacion(Instant fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getUsuarioActualizacion() {
        return this.usuarioActualizacion;
    }

    public Triaje usuarioActualizacion(String usuarioActualizacion) {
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

    public Triaje cita(CitaMedica citaMedica) {
        this.setCita(citaMedica);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Triaje)) {
            return false;
        }
        return getId() != null && getId().equals(((Triaje) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Triaje{" +
            "id=" + getId() +
            ", fechaHoraTriaje='" + getFechaHoraTriaje() + "'" +
            ", sintomas='" + getSintomas() + "'" +
            ", presionArterial='" + getPresionArterial() + "'" +
            ", frecuenciaCardiaca=" + getFrecuenciaCardiaca() +
            ", frecuenciaRespiratoria=" + getFrecuenciaRespiratoria() +
            ", saturacionOxigeno=" + getSaturacionOxigeno() +
            ", temperatura=" + getTemperatura() +
            ", pesoKg=" + getPesoKg() +
            ", tallaCm=" + getTallaCm() +
            ", prioridad='" + getPrioridad() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", usuarioCreacion='" + getUsuarioCreacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", usuarioActualizacion='" + getUsuarioActualizacion() + "'" +
            "}";
    }
}
