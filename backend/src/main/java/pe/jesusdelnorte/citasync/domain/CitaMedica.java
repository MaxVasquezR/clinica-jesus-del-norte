package pe.jesusdelnorte.citasync.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;

/**
 * Cita médica. precioConsulta congela la tarifa vigente al reservar.
 */
@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "cita_medica")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CitaMedica implements Serializable, EntidadAuditable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Pattern(regexp = "^CJN-[0-9]{4}-[0-9]{4}$")
    @Column(name = "codigo_cita", nullable = false, unique = true)
    private String codigoCita;

    @NotNull
    @Column(name = "fecha_hora_cita", nullable = false)
    private Instant fechaHoraCita;

    @Size(max = 500)
    @Column(name = "motivo_consulta", length = 500)
    private String motivoConsulta;

    @NotNull
    @DecimalMin(value = "0")
    @DecimalMax(value = "99999.99")
    @Column(name = "precio_consulta", precision = 21, scale = 2, nullable = false)
    private BigDecimal precioConsulta;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoCita estado;

    @Column(name = "fecha_hora_llegada")
    private Instant fechaHoraLlegada;

    @Size(max = 500)
    @Column(name = "observacion_cancelacion", length = 500)
    private String observacionCancelacion;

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

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "cita")
    @JsonIgnoreProperties(value = { "cita" }, allowSetters = true)
    private Set<HistorialCita> historialCitas = new HashSet<>();

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "cita")
    @JsonIgnoreProperties(value = { "cita" }, allowSetters = true)
    private Set<PagoTransaccion> pagos = new HashSet<>();

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "persona", "aseguradora" }, allowSetters = true)
    private Paciente paciente;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "persona", "especialidadAsignadas", "horarios" }, allowSetters = true)
    private Medico medico;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "medicoAsignados" }, allowSetters = true)
    private Especialidad especialidad;

    @JsonIgnoreProperties(value = { "cita" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "cita")
    private Triaje triaje;

    @JsonIgnoreProperties(value = { "cita", "diagnosticos", "recetaDetalles" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "cita")
    private AtencionMedica atencion;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public CitaMedica id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigoCita() {
        return this.codigoCita;
    }

    public CitaMedica codigoCita(String codigoCita) {
        this.setCodigoCita(codigoCita);
        return this;
    }

    public void setCodigoCita(String codigoCita) {
        this.codigoCita = codigoCita;
    }

    public Instant getFechaHoraCita() {
        return this.fechaHoraCita;
    }

    public CitaMedica fechaHoraCita(Instant fechaHoraCita) {
        this.setFechaHoraCita(fechaHoraCita);
        return this;
    }

    public void setFechaHoraCita(Instant fechaHoraCita) {
        this.fechaHoraCita = fechaHoraCita;
    }

    public String getMotivoConsulta() {
        return this.motivoConsulta;
    }

    public CitaMedica motivoConsulta(String motivoConsulta) {
        this.setMotivoConsulta(motivoConsulta);
        return this;
    }

    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }

    public BigDecimal getPrecioConsulta() {
        return this.precioConsulta;
    }

    public CitaMedica precioConsulta(BigDecimal precioConsulta) {
        this.setPrecioConsulta(precioConsulta);
        return this;
    }

    public void setPrecioConsulta(BigDecimal precioConsulta) {
        this.precioConsulta = precioConsulta;
    }

    public EstadoCita getEstado() {
        return this.estado;
    }

    public CitaMedica estado(EstadoCita estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(EstadoCita estado) {
        this.estado = estado;
    }

    public Instant getFechaHoraLlegada() {
        return this.fechaHoraLlegada;
    }

    public CitaMedica fechaHoraLlegada(Instant fechaHoraLlegada) {
        this.setFechaHoraLlegada(fechaHoraLlegada);
        return this;
    }

    public void setFechaHoraLlegada(Instant fechaHoraLlegada) {
        this.fechaHoraLlegada = fechaHoraLlegada;
    }

    public String getObservacionCancelacion() {
        return this.observacionCancelacion;
    }

    public CitaMedica observacionCancelacion(String observacionCancelacion) {
        this.setObservacionCancelacion(observacionCancelacion);
        return this;
    }

    public void setObservacionCancelacion(String observacionCancelacion) {
        this.observacionCancelacion = observacionCancelacion;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public CitaMedica fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return this.usuarioCreacion;
    }

    public CitaMedica usuarioCreacion(String usuarioCreacion) {
        this.setUsuarioCreacion(usuarioCreacion);
        return this;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Instant getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public CitaMedica fechaActualizacion(Instant fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getUsuarioActualizacion() {
        return this.usuarioActualizacion;
    }

    public CitaMedica usuarioActualizacion(String usuarioActualizacion) {
        this.setUsuarioActualizacion(usuarioActualizacion);
        return this;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public Set<HistorialCita> getHistorialCitas() {
        return this.historialCitas;
    }

    public void setHistorialCitas(Set<HistorialCita> historialCitas) {
        if (this.historialCitas != null) {
            this.historialCitas.forEach(i -> i.setCita(null));
        }
        if (historialCitas != null) {
            historialCitas.forEach(i -> i.setCita(this));
        }
        this.historialCitas = historialCitas;
    }

    public CitaMedica historialCitas(Set<HistorialCita> historialCitas) {
        this.setHistorialCitas(historialCitas);
        return this;
    }

    public CitaMedica addHistorialCita(HistorialCita historialCita) {
        this.historialCitas.add(historialCita);
        historialCita.setCita(this);
        return this;
    }

    public CitaMedica removeHistorialCita(HistorialCita historialCita) {
        this.historialCitas.remove(historialCita);
        historialCita.setCita(null);
        return this;
    }

    public Set<PagoTransaccion> getPagos() {
        return this.pagos;
    }

    public void setPagos(Set<PagoTransaccion> pagoTransaccions) {
        if (this.pagos != null) {
            this.pagos.forEach(i -> i.setCita(null));
        }
        if (pagoTransaccions != null) {
            pagoTransaccions.forEach(i -> i.setCita(this));
        }
        this.pagos = pagoTransaccions;
    }

    public CitaMedica pagos(Set<PagoTransaccion> pagoTransaccions) {
        this.setPagos(pagoTransaccions);
        return this;
    }

    public CitaMedica addPago(PagoTransaccion pagoTransaccion) {
        this.pagos.add(pagoTransaccion);
        pagoTransaccion.setCita(this);
        return this;
    }

    public CitaMedica removePago(PagoTransaccion pagoTransaccion) {
        this.pagos.remove(pagoTransaccion);
        pagoTransaccion.setCita(null);
        return this;
    }

    public Paciente getPaciente() {
        return this.paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public CitaMedica paciente(Paciente paciente) {
        this.setPaciente(paciente);
        return this;
    }

    public Medico getMedico() {
        return this.medico;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public CitaMedica medico(Medico medico) {
        this.setMedico(medico);
        return this;
    }

    public Especialidad getEspecialidad() {
        return this.especialidad;
    }

    public void setEspecialidad(Especialidad especialidad) {
        this.especialidad = especialidad;
    }

    public CitaMedica especialidad(Especialidad especialidad) {
        this.setEspecialidad(especialidad);
        return this;
    }

    public Triaje getTriaje() {
        return this.triaje;
    }

    public void setTriaje(Triaje triaje) {
        if (this.triaje != null) {
            this.triaje.setCita(null);
        }
        if (triaje != null) {
            triaje.setCita(this);
        }
        this.triaje = triaje;
    }

    public CitaMedica triaje(Triaje triaje) {
        this.setTriaje(triaje);
        return this;
    }

    public AtencionMedica getAtencion() {
        return this.atencion;
    }

    public void setAtencion(AtencionMedica atencionMedica) {
        if (this.atencion != null) {
            this.atencion.setCita(null);
        }
        if (atencionMedica != null) {
            atencionMedica.setCita(this);
        }
        this.atencion = atencionMedica;
    }

    public CitaMedica atencion(AtencionMedica atencionMedica) {
        this.setAtencion(atencionMedica);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CitaMedica)) {
            return false;
        }
        return getId() != null && getId().equals(((CitaMedica) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CitaMedica{" +
            "id=" + getId() +
            ", codigoCita='" + getCodigoCita() + "'" +
            ", fechaHoraCita='" + getFechaHoraCita() + "'" +
            ", motivoConsulta='" + getMotivoConsulta() + "'" +
            ", precioConsulta=" + getPrecioConsulta() +
            ", estado='" + getEstado() + "'" +
            ", fechaHoraLlegada='" + getFechaHoraLlegada() + "'" +
            ", observacionCancelacion='" + getObservacionCancelacion() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", usuarioCreacion='" + getUsuarioCreacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", usuarioActualizacion='" + getUsuarioActualizacion() + "'" +
            "}";
    }
}
