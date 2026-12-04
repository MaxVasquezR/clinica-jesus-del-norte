package pe.jesusdelnorte.citasync.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import pe.jesusdelnorte.citasync.domain.enumeration.PrioridadTriaje;

/**
 * A DTO for the {@link pe.jesusdelnorte.citasync.domain.Triaje} entity.
 */
@Schema(description = "Registro de triaje de una cita.")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TriajeDTO implements Serializable {

    private Long id;

    @NotNull
    private Instant fechaHoraTriaje;

    @Size(max = 500)
    private String sintomas;

    @Size(max = 20)
    @Pattern(regexp = "^[0-9]{2,3}[/][0-9]{2,3}$")
    private String presionArterial;

    @Min(value = 30)
    @Max(value = 250)
    private Integer frecuenciaCardiaca;

    @Min(value = 5)
    @Max(value = 70)
    private Integer frecuenciaRespiratoria;

    @Min(value = 0)
    @Max(value = 100)
    private Integer saturacionOxigeno;

    @DecimalMin(value = "30")
    @DecimalMax(value = "45")
    private BigDecimal temperatura;

    @DecimalMin(value = "1")
    @DecimalMax(value = "300")
    private BigDecimal pesoKg;

    @DecimalMin(value = "30")
    @DecimalMax(value = "250")
    private BigDecimal tallaCm;

    @NotNull
    private PrioridadTriaje prioridad;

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

    public Instant getFechaHoraTriaje() {
        return fechaHoraTriaje;
    }

    public void setFechaHoraTriaje(Instant fechaHoraTriaje) {
        this.fechaHoraTriaje = fechaHoraTriaje;
    }

    public String getSintomas() {
        return sintomas;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public String getPresionArterial() {
        return presionArterial;
    }

    public void setPresionArterial(String presionArterial) {
        this.presionArterial = presionArterial;
    }

    public Integer getFrecuenciaCardiaca() {
        return frecuenciaCardiaca;
    }

    public void setFrecuenciaCardiaca(Integer frecuenciaCardiaca) {
        this.frecuenciaCardiaca = frecuenciaCardiaca;
    }

    public Integer getFrecuenciaRespiratoria() {
        return frecuenciaRespiratoria;
    }

    public void setFrecuenciaRespiratoria(Integer frecuenciaRespiratoria) {
        this.frecuenciaRespiratoria = frecuenciaRespiratoria;
    }

    public Integer getSaturacionOxigeno() {
        return saturacionOxigeno;
    }

    public void setSaturacionOxigeno(Integer saturacionOxigeno) {
        this.saturacionOxigeno = saturacionOxigeno;
    }

    public BigDecimal getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(BigDecimal temperatura) {
        this.temperatura = temperatura;
    }

    public BigDecimal getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(BigDecimal pesoKg) {
        this.pesoKg = pesoKg;
    }

    public BigDecimal getTallaCm() {
        return tallaCm;
    }

    public void setTallaCm(BigDecimal tallaCm) {
        this.tallaCm = tallaCm;
    }

    public PrioridadTriaje getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(PrioridadTriaje prioridad) {
        this.prioridad = prioridad;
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
        if (!(o instanceof TriajeDTO)) {
            return false;
        }

        TriajeDTO triajeDTO = (TriajeDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, triajeDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TriajeDTO{" +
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
            ", cita=" + getCita() +
            "}";
    }
}
