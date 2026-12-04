package pe.jesusdelnorte.citasync.service.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;

/**
 * A DTO for the {@link pe.jesusdelnorte.citasync.domain.Usuario} entity.
 */
@Schema(description = "Cuenta con la que el personal inicia sesión. La contraseña nunca se guarda en texto plano.")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class UsuarioDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(min = 4, max = 50)
    private String username;

    @NotNull
    @Size(max = 100)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String contrasenaHash;

    @NotNull
    private Boolean activo;

    @NotNull
    @Min(value = 0)
    private Integer intentosFallidos;

    private Instant bloqueadoHasta;

    private Instant ultimoAcceso;

    @Size(max = 100)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String refreshTokenHash;

    private Instant refreshTokenExpira;

    private Instant fechaCreacion;

    @Size(max = 50)
    private String usuarioCreacion;

    private Instant fechaActualizacion;

    @Size(max = 50)
    private String usuarioActualizacion;

    @NotNull
    private PersonaDTO persona;

    @NotNull
    private RolDTO rol;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    public void setContrasenaHash(String contrasenaHash) {
        this.contrasenaHash = contrasenaHash;
    }

    public Boolean getActivo() {
        return activo;
    }

    public void setActivo(Boolean activo) {
        this.activo = activo;
    }

    public Integer getIntentosFallidos() {
        return intentosFallidos;
    }

    public void setIntentosFallidos(Integer intentosFallidos) {
        this.intentosFallidos = intentosFallidos;
    }

    public Instant getBloqueadoHasta() {
        return bloqueadoHasta;
    }

    public void setBloqueadoHasta(Instant bloqueadoHasta) {
        this.bloqueadoHasta = bloqueadoHasta;
    }

    public Instant getUltimoAcceso() {
        return ultimoAcceso;
    }

    public void setUltimoAcceso(Instant ultimoAcceso) {
        this.ultimoAcceso = ultimoAcceso;
    }

    public String getRefreshTokenHash() {
        return refreshTokenHash;
    }

    public void setRefreshTokenHash(String refreshTokenHash) {
        this.refreshTokenHash = refreshTokenHash;
    }

    public Instant getRefreshTokenExpira() {
        return refreshTokenExpira;
    }

    public void setRefreshTokenExpira(Instant refreshTokenExpira) {
        this.refreshTokenExpira = refreshTokenExpira;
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

    public PersonaDTO getPersona() {
        return persona;
    }

    public void setPersona(PersonaDTO persona) {
        this.persona = persona;
    }

    public RolDTO getRol() {
        return rol;
    }

    public void setRol(RolDTO rol) {
        this.rol = rol;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof UsuarioDTO)) {
            return false;
        }

        UsuarioDTO usuarioDTO = (UsuarioDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, usuarioDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "UsuarioDTO{" +
            "id=" + getId() +
            ", username='" + getUsername() + "'" +
            ", contrasenaHash='" + getContrasenaHash() + "'" +
            ", activo='" + getActivo() + "'" +
            ", intentosFallidos=" + getIntentosFallidos() +
            ", bloqueadoHasta='" + getBloqueadoHasta() + "'" +
            ", ultimoAcceso='" + getUltimoAcceso() + "'" +
            ", refreshTokenHash='" + getRefreshTokenHash() + "'" +
            ", refreshTokenExpira='" + getRefreshTokenExpira() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", usuarioCreacion='" + getUsuarioCreacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", usuarioActualizacion='" + getUsuarioActualizacion() + "'" +
            ", persona=" + getPersona() +
            ", rol=" + getRol() +
            "}";
    }
}
