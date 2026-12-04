package pe.jesusdelnorte.citasync.service.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoPago;
import pe.jesusdelnorte.citasync.domain.enumeration.MetodoPago;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoComprobante;

/**
 * A DTO for the {@link pe.jesusdelnorte.citasync.domain.PagoTransaccion} entity.
 */
@Schema(description = "Transacción de pago. Una cita acepta varias: un pago anulado se reemplaza por otro.")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PagoTransaccionDTO implements Serializable {

    private Long id;

    @NotNull
    @Pattern(regexp = "^TXN-[0-9]{8}-[0-9]{5}$")
    private String codigoTransaccion;

    @NotNull
    @DecimalMin(value = "0.01")
    @DecimalMax(value = "99999.99")
    private BigDecimal montoTotal;

    @NotNull
    private MetodoPago metodoPago;

    @NotNull
    private EstadoPago estadoPago;

    @Size(max = 40)
    private String numeroOperacion;

    @NotNull
    private TipoComprobante tipoComprobante;

    @NotNull
    @Pattern(regexp = "^[BF][0-9]{3}-[0-9]{6,8}$")
    private String numeroComprobante;

    @Pattern(regexp = "^(10|15|17|20)[0-9]{9}$")
    private String rucCliente;

    @Size(max = 150)
    private String razonSocialCliente;

    @Size(max = 300)
    private String motivoAnulacion;

    @NotNull
    private Instant fechaHoraPago;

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

    public String getCodigoTransaccion() {
        return codigoTransaccion;
    }

    public void setCodigoTransaccion(String codigoTransaccion) {
        this.codigoTransaccion = codigoTransaccion;
    }

    public BigDecimal getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(BigDecimal montoTotal) {
        this.montoTotal = montoTotal;
    }

    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public EstadoPago getEstadoPago() {
        return estadoPago;
    }

    public void setEstadoPago(EstadoPago estadoPago) {
        this.estadoPago = estadoPago;
    }

    public String getNumeroOperacion() {
        return numeroOperacion;
    }

    public void setNumeroOperacion(String numeroOperacion) {
        this.numeroOperacion = numeroOperacion;
    }

    public TipoComprobante getTipoComprobante() {
        return tipoComprobante;
    }

    public void setTipoComprobante(TipoComprobante tipoComprobante) {
        this.tipoComprobante = tipoComprobante;
    }

    public String getNumeroComprobante() {
        return numeroComprobante;
    }

    public void setNumeroComprobante(String numeroComprobante) {
        this.numeroComprobante = numeroComprobante;
    }

    public String getRucCliente() {
        return rucCliente;
    }

    public void setRucCliente(String rucCliente) {
        this.rucCliente = rucCliente;
    }

    public String getRazonSocialCliente() {
        return razonSocialCliente;
    }

    public void setRazonSocialCliente(String razonSocialCliente) {
        this.razonSocialCliente = razonSocialCliente;
    }

    public String getMotivoAnulacion() {
        return motivoAnulacion;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public Instant getFechaHoraPago() {
        return fechaHoraPago;
    }

    public void setFechaHoraPago(Instant fechaHoraPago) {
        this.fechaHoraPago = fechaHoraPago;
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
        if (!(o instanceof PagoTransaccionDTO)) {
            return false;
        }

        PagoTransaccionDTO pagoTransaccionDTO = (PagoTransaccionDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, pagoTransaccionDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PagoTransaccionDTO{" +
            "id=" + getId() +
            ", codigoTransaccion='" + getCodigoTransaccion() + "'" +
            ", montoTotal=" + getMontoTotal() +
            ", metodoPago='" + getMetodoPago() + "'" +
            ", estadoPago='" + getEstadoPago() + "'" +
            ", numeroOperacion='" + getNumeroOperacion() + "'" +
            ", tipoComprobante='" + getTipoComprobante() + "'" +
            ", numeroComprobante='" + getNumeroComprobante() + "'" +
            ", rucCliente='" + getRucCliente() + "'" +
            ", razonSocialCliente='" + getRazonSocialCliente() + "'" +
            ", motivoAnulacion='" + getMotivoAnulacion() + "'" +
            ", fechaHoraPago='" + getFechaHoraPago() + "'" +
            ", fechaCreacion='" + getFechaCreacion() + "'" +
            ", usuarioCreacion='" + getUsuarioCreacion() + "'" +
            ", fechaActualizacion='" + getFechaActualizacion() + "'" +
            ", usuarioActualizacion='" + getUsuarioActualizacion() + "'" +
            ", cita=" + getCita() +
            "}";
    }
}
