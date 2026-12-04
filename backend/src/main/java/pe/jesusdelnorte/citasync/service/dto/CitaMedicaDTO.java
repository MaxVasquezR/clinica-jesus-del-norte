package pe.jesusdelnorte.citasync.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;

/**
 * A DTO for the {@link pe.jesusdelnorte.citasync.domain.CitaMedica} entity.
 */
@Schema(description = "Cita médica. precioConsulta congela la tarifa vigente al reservar.")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class CitaMedicaDTO implements Serializable {

    private Long id;

    @NotNull
    @Pattern(regexp = "^CJN-[0-9]{4}-[0-9]{4}$")
    private String codigoCita;

    @NotNull
    private Instant fechaHoraCita;

    @Size(max = 500)
    private String motivoConsulta;

    @NotNull
    @DecimalMin(value = "0")
    @DecimalMax(value = "99999.99")
    private BigDecimal precioConsulta;

    @NotNull
    private EstadoCita estado;

    private Instant fechaHoraLlegada;

    @Size(max = 500)
    private String observacionCancelacion;

    private Instant fechaCreacion;

    @Size(max = 50)
    private String usuarioCreacion;

    private Instant fechaActualizacion;

    @Size(max = 50)
    private String usuarioActualizacion;

    @NotNull
    private PacienteDTO paciente;

    @NotNull
    private MedicoDTO medico;

    @NotNull
    private EspecialidadDTO especialidad;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigoCita() {
        return codigoCita;
    }

    public void setCodigoCita(String codigoCita) {
        this.codigoCita = codigoCita;
    }

    public Instant getFechaHoraCita() {
        return fechaHoraCita;
    }

    public void setFechaHoraCita(Instant fechaHoraCita) {
        this.fechaHoraCita = fechaHoraCita;
    }

    public String getMotivoConsulta() {
        return motivoConsulta;
    }

    public void setMotivoConsulta(String motivoConsulta) {
        this.motivoConsulta = motivoConsulta;
    }

    public BigDecimal getPrecioConsulta() {
        return precioConsulta;
    }

    public void setPrecioConsulta(BigDecimal precioConsulta) {
        this.precioConsulta = precioConsulta;
    }

    public EstadoCita getEstado() {
        return estado;
    }

    public void setEstado(EstadoCita estado) {
        this.estado = estado;
    }

    public Instant getFechaHoraLlegada() {
        return fechaHoraLlegada;
    }

    public void setFechaHoraLlegada(Instant fechaHoraLlegada) {
        this.fechaHoraLlegada = fechaHoraLlegada;
    }

    public String getObservacionCancelacion() {
        return observacionCancelacion;
    }

    public void setObservacionCancelacion(String observacionCancelacion) {
        this.observacionCancelacion = observacionCancelacion;
    }

    public Instant getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return usuarioCreacion;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Instant getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getUsuarioActualizacion() {
        return usuarioActualizacion;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public PacienteDTO getPaciente() {
        return paciente;
    }

    public void setPaciente(PacienteDTO paciente) {
        this.paciente = paciente;
    }

    public MedicoDTO getMedico() {
        return medico;
    }

    public void setMedico(MedicoDTO medico) {
        this.medico = medico;
    }

    public EspecialidadDTO getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(EspecialidadDTO especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CitaMedicaDTO)) {
            return false;
        }

        CitaMedicaDTO citaMedicaDTO = (CitaMedicaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, citaMedicaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "CitaMedicaDTO{" +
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
            ", paciente=" + getPaciente() +
            ", medico=" + getMedico() +
            ", especialidad=" + getEspecialidad() +
            "}";
    }
}
