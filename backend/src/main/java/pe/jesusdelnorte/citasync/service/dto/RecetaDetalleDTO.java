package pe.jesusdelnorte.citasync.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link pe.jesusdelnorte.citasync.domain.RecetaDetalle} entity.
 */
@Schema(description = "Medicamento recetado en una atención.")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class RecetaDetalleDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 150)
    private String medicamento;

    @NotNull
    @Size(max = 50)
    private String dosis;

    @NotNull
    @Size(max = 50)
    private String frecuencia;

    @NotNull
    @Min(value = 1)
    @Max(value = 365)
    private Integer duracionDias;

    @Size(max = 500)
    private String indicaciones;

    private Instant fechaCreacion;

    @Size(max = 50)
    private String usuarioCreacion;

    private Instant fechaActualizacion;

    @Size(max = 50)
    private String usuarioActualizacion;

    @NotNull
    private AtencionMedicaDTO atencion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(String medicamento) {
        this.medicamento = medicamento;
    }

    public String getDosis() {
        return dosis;
    }

    public void setDosis(String dosis) {
        this.dosis = dosis;
    }

    public String getFrecuencia() {
        return frecuencia;
    }

    public void setFrecuencia(String frecuencia) {
        this.frecuencia = frecuencia;
    }

    public Integer getDuracionDias() {
        return duracionDias;
    }

    public void setDuracionDias(Integer duracionDias) {
        this.duracionDias = duracionDias;
    }

    public String getIndicaciones() {
        return indicaciones;
    }

    public void setIndicaciones(String indicaciones) {
        this.indicaciones = indicaciones;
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

    public AtencionMedicaDTO getAtencion() {
        return atencion;
    }

    public void setAtencion(AtencionMedicaDTO atencion) {
        this.atencion = atencion;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof RecetaDetalleDTO)) {
            return false;
        }

        RecetaDetalleDTO recetaDetalleDTO = (RecetaDetalleDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, recetaDetalleDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "RecetaDetalleDTO{" +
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
            ", atencion=" + getAtencion() +
            "}";
    }
}
