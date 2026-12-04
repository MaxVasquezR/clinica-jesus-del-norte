package pe.jesusdelnorte.citasync.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import pe.jesusdelnorte.citasync.domain.enumeration.DiaSemana;

/**
 * A DTO for the {@link pe.jesusdelnorte.citasync.domain.HorarioMedico} entity.
 */
@Schema(description = "Bloque semanal de atención de un médico, en HH:mm.")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class HorarioMedicoDTO implements Serializable {

    private Long id;

    @NotNull
    private DiaSemana diaSemana;

    @NotNull
    @Pattern(regexp = "^([01][0-9]|2[0-3]):[0-5][0-9]$")
    private String horaInicio;

    @NotNull
    @Pattern(regexp = "^([01][0-9]|2[0-3]):[0-5][0-9]$")
    private String horaFin;

    @NotNull
    @Min(value = 5)
    @Max(value = 240)
    private Integer duracionCitaMinutos;

    @Size(max = 20)
    private String consultorio;

    @NotNull
    private Boolean activo;

    private Instant fechaCreacion;

    @Size(max = 50)
    private String usuarioCreacion;

    private Instant fechaActualizacion;

    @Size(max = 50)
    private String usuarioActualizacion;

    @NotNull
    private MedicoDTO medico;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DiaSemana getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(DiaSemana diaSemana) {
        this.diaSemana = diaSemana;
    }

    public String getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
    }

    public String getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
    }

    public Integer getDuracionCitaMinutos() {
        return duracionCitaMinutos;
    }

    public void setDuracionCitaMinutos(Integer duracionCitaMinutos) {
        this.duracionCitaMinutos = duracionCitaMinutos;
    }

    public String getConsultorio() {
        return consultorio;
    }

    public void setConsultorio(String consultorio) {
        this.consultorio = consultorio;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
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

    public MedicoDTO getMedico() {
        return medico;
    }

    public void setMedico(MedicoDTO medico) {
        this.medico = medico;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof HorarioMedicoDTO)) {
            return false;
        }

        HorarioMedicoDTO horarioMedicoDTO = (HorarioMedicoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, horarioMedicoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "HorarioMedicoDTO{" +
            "id=" + getId() +
            ", diaSemana='" + getDiaSemana() + "'" +
            ", horaInicio='" + getHoraInicio() + "'" +
            ", horaFin='" + getHoraFin() + "'" +
            ", duracionCitaMinutos=" + getDuracionCitaMinutos() +
            ", consultorio='" + getConsultorio() + "'" +
            ", activo='" + getActivo() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", usuarioCreacion='" + getUsuarioCreacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", usuarioActualizacion='" + getUsuarioActualizacion() + "'" +
            ", medico=" + getMedico() +
            "}";
    }
}
