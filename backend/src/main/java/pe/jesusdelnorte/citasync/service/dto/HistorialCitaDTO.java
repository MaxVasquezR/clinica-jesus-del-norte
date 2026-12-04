package pe.jesusdelnorte.citasync.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;

/**
 * A DTO for the {@link pe.jesusdelnorte.citasync.domain.HistorialCita} entity.
 */
@Schema(description = "Cada cambio de estado de una cita. Cuándo y quién: fechaCreacion y usuarioCreacion.")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class HistorialCitaDTO implements Serializable {

    private Long id;

    private EstadoCita estadoAnterior;

    @NotNull
    private EstadoCita estadoNuevo;

    @Size(max = 500)
    private String observacion;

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

    public EstadoCita getEstadoAnterior() {
        return estadoAnterior;
    }

    public void setEstadoAnterior(EstadoCita estadoAnterior) {
        this.estadoAnterior = estadoAnterior;
    }

    public EstadoCita getEstadoNuevo() {
        return estadoNuevo;
    }

    public void setEstadoNuevo(EstadoCita estadoNuevo) {
        this.estadoNuevo = estadoNuevo;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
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
        if (!(o instanceof HistorialCitaDTO)) {
            return false;
        }

        HistorialCitaDTO historialCitaDTO = (HistorialCitaDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, historialCitaDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "HistorialCitaDTO{" +
            "id=" + getId() +
            ", estadoAnterior='" + getEstadoAnterior() + "'" +
            ", estadoNuevo='" + getEstadoNuevo() + "'" +
            ", observacion='" + getObservacion() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", usuarioCreacion='" + getUsuarioCreacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", usuarioActualizacion='" + getUsuarioActualizacion() + "'" +
            ", cita=" + getCita() +
            "}";
    }
}
