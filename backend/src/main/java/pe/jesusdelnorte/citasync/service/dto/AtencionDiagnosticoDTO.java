package pe.jesusdelnorte.citasync.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link pe.jesusdelnorte.citasync.domain.AtencionDiagnostico} entity.
 */
@Schema(description = "Diagnóstico CIE-10 registrado en una atención.")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class AtencionDiagnosticoDTO implements Serializable {

    private Long id;

    @NotNull
    private Boolean principal;

    @Size(max = 500)
    private String observacion;

    private Instant fechaCreacion;

    @Size(max = 50)
    private String usuarioCreacion;

    private Instant fechaActualizacion;

    @Size(max = 50)
    private String usuarioActualizacion;

    @NotNull
    private Cie10DTO cie10;

    @NotNull
    private AtencionMedicaDTO atencion;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getPrincipal() {
        return principal;
    }

    public void setPrincipal(Boolean principal) {
        this.principal = principal;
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

    public Cie10DTO getCie10() {
        return cie10;
    }

    public void setCie10(Cie10DTO cie10) {
        this.cie10 = cie10;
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
        if (!(o instanceof AtencionDiagnosticoDTO)) {
            return false;
        }

        AtencionDiagnosticoDTO atencionDiagnosticoDTO = (AtencionDiagnosticoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, atencionDiagnosticoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "AtencionDiagnosticoDTO{" +
            "id=" + getId() +
            ", principal='" + getPrincipal() + "'" +
            ", observacion='" + getObservacion() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", usuarioCreacion='" + getUsuarioCreacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", usuarioActualizacion='" + getUsuarioActualizacion() + "'" +
            ", cie10=" + getCie10() +
            ", atencion=" + getAtencion() +
            "}";
    }
}
