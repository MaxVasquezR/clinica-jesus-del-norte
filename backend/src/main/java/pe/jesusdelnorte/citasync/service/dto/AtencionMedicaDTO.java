package pe.jesusdelnorte.citasync.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoAtencion;

/**
 * A DTO for the {@link pe.jesusdelnorte.citasync.domain.AtencionMedica} entity.
 */
@Schema(description = "Atención médica de una cita: la historia clínica es el conjunto de atenciones del paciente.")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AtencionMedicaDTO implements Serializable {

    private Long id;

    @NotNull
    private Instant fechaHoraInicio;

    private Instant fechaHoraFin;

    @Size(max = 1000)
    private String evolucion;

    @Size(max = 1000)
    private String tratamiento;

    @NotNull
    private EstadoAtencion estado;

    private Instant fechaCreacion;

    @Size(max = 50)
    private String usuarioCreacion;

    private Instant fechaActualizacion;

    @Size(max = 50)
    private String usuarioActualizacion;

    @NotNull
    private CitaMedicaDTO cita;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(Instant fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public Instant getFechaHoraFin() {
        return fechaHoraFin;
    }

    public void setFechaHoraFin(Instant fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public String getEvolucion() {
        return evolucion;
    }

    public void setEvolucion(String evolucion) {
        this.evolucion = evolucion;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public EstadoAtencion getEstado() {
        return estado;
    }

    public void setEstado(EstadoAtencion estado) {
        this.estado = estado;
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

    public CitaMedicaDTO getCita() {
        return cita;
    }

    public void setCita(CitaMedicaDTO cita) {
        this.cita = cita;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof AtencionMedicaDTO)) {
            return false;
        }

        AtencionMedicaDTO atencionMedicaDTO = (AtencionMedicaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, atencionMedicaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AtencionMedicaDTO{" +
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
            ", cita=" + getCita() +
            "}";
    }
}
