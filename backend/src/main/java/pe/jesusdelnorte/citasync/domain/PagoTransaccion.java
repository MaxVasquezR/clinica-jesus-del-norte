package pe.jesusdelnorte.citasync.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.Instant;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoPago;
import pe.jesusdelnorte.citasync.domain.enumeration.MetodoPago;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoComprobante;

/**
 * Transacción de pago. Una cita acepta varias: un pago anulado se reemplaza por otro.
 */
@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "pago_transaccion")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class PagoTransaccion implements Serializable, EntidadAuditable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotNull
    @Pattern(regexp = "^TXN-[0-9]{8}-[0-9]{5}$")
    @Column(name = "codigo_transaccion", nullable = false, unique = true)
    private String codigoTransaccion;

    @NotNull
    @DecimalMin(value = "0.01")
    @DecimalMax(value = "99999.99")
    @Column(name = "monto_total", precision = 21, scale = 2, nullable = false)
    private BigDecimal montoTotal;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "metodo_pago", nullable = false)
    private MetodoPago metodoPago;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado_pago", nullable = false)
    private EstadoPago estadoPago;

    @Size(max = 40)
    @Column(name = "numero_operacion", length = 40)
    private String numeroOperacion;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_comprobante", nullable = false)
    private TipoComprobante tipoComprobante;

    @NotNull
    @Pattern(regexp = "^[BF][0-9]{3}-[0-9]{6,8}$")
    @Column(name = "numero_comprobante", nullable = false, unique = true)
    private String numeroComprobante;

    @Pattern(regexp = "^(10|15|17|20)[0-9]{9}$")
    @Column(name = "ruc_cliente")
    private String rucCliente;

    @Size(max = 150)
    @Column(name = "razon_social_cliente", length = 150)
    private String razonSocialCliente;

    @Size(max = 300)
    @Column(name = "motivo_anulacion", length = 300)
    private String motivoAnulacion;

    @NotNull
    @Column(name = "fecha_hora_pago", nullable = false)
    private Instant fechaHoraPago;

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

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(
        value = { "historialCitas", "pagos", "paciente", "medico", "especialidad", "triaje", "atencion" },
        allowSetters = true
    )
    private CitaMedica cita;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public PagoTransaccion id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigoTransaccion() {
        return this.codigoTransaccion;
    }

    public PagoTransaccion codigoTransaccion(String codigoTransaccion) {
        this.setCodigoTransaccion(codigoTransaccion);
        return this;
    }

    public void setCodigoTransaccion(String codigoTransaccion) {
        this.codigoTransaccion = codigoTransaccion;
    }

    public BigDecimal getMontoTotal() {
        return this.montoTotal;
    }

    public PagoTransaccion montoTotal(BigDecimal montoTotal) {
        this.setMontoTotal(montoTotal);
        return this;
    }

    public void setMontoTotal(BigDecimal montoTotal) {
        this.montoTotal = montoTotal;
    }

    public MetodoPago getMetodoPago() {
        return this.metodoPago;
    }

    public PagoTransaccion metodoPago(MetodoPago metodoPago) {
        this.setMetodoPago(metodoPago);
        return this;
    }

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }

    public EstadoPago getEstadoPago() {
        return this.estadoPago;
    }

    public PagoTransaccion estadoPago(EstadoPago estadoPago) {
        this.setEstadoPago(estadoPago);
        return this;
    }

    public void setEstadoPago(EstadoPago estadoPago) {
        this.estadoPago = estadoPago;
    }

    public String getNumeroOperacion() {
        return this.numeroOperacion;
    }

    public PagoTransaccion numeroOperacion(String numeroOperacion) {
        this.setNumeroOperacion(numeroOperacion);
        return this;
    }

    public void setNumeroOperacion(String numeroOperacion) {
        this.numeroOperacion = numeroOperacion;
    }

    public TipoComprobante getTipoComprobante() {
        return this.tipoComprobante;
    }

    public PagoTransaccion tipoComprobante(TipoComprobante tipoComprobante) {
        this.setTipoComprobante(tipoComprobante);
        return this;
    }

    public void setTipoComprobante(TipoComprobante tipoComprobante) {
        this.tipoComprobante = tipoComprobante;
    }

    public String getNumeroComprobante() {
        return this.numeroComprobante;
    }

    public PagoTransaccion numeroComprobante(String numeroComprobante) {
        this.setNumeroComprobante(numeroComprobante);
        return this;
    }

    public void setNumeroComprobante(String numeroComprobante) {
        this.numeroComprobante = numeroComprobante;
    }

    public String getRucCliente() {
        return this.rucCliente;
    }

    public PagoTransaccion rucCliente(String rucCliente) {
        this.setRucCliente(rucCliente);
        return this;
    }

    public void setRucCliente(String rucCliente) {
        this.rucCliente = rucCliente;
    }

    public String getRazonSocialCliente() {
        return this.razonSocialCliente;
    }

    public PagoTransaccion razonSocialCliente(String razonSocialCliente) {
        this.setRazonSocialCliente(razonSocialCliente);
        return this;
    }

    public void setRazonSocialCliente(String razonSocialCliente) {
        this.razonSocialCliente = razonSocialCliente;
    }

    public String getMotivoAnulacion() {
        return this.motivoAnulacion;
    }

    public PagoTransaccion motivoAnulacion(String motivoAnulacion) {
        this.setMotivoAnulacion(motivoAnulacion);
        return this;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public Instant getFechaHoraPago() {
        return this.fechaHoraPago;
    }

    public PagoTransaccion fechaHoraPago(Instant fechaHoraPago) {
        this.setFechaHoraPago(fechaHoraPago);
        return this;
    }

    public void setFechaHoraPago(Instant fechaHoraPago) {
        this.fechaHoraPago = fechaHoraPago;
    }

    public Instant getFechaCreacion() {
        return this.fechaCreacion;
    }

    public PagoTransaccion fechaCreacion(Instant fechaCreacion) {
        this.setFechaCreacion(fechaCreacion);
        return this;
    }

    public void setFechaCreacion(Instant fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getUsuarioCreacion() {
        return this.usuarioCreacion;
    }

    public PagoTransaccion usuarioCreacion(String usuarioCreacion) {
        this.setUsuarioCreacion(usuarioCreacion);
        return this;
    }

    public void setUsuarioCreacion(String usuarioCreacion) {
        this.usuarioCreacion = usuarioCreacion;
    }

    public Instant getFechaActualizacion() {
        return this.fechaActualizacion;
    }

    public PagoTransaccion fechaActualizacion(Instant fechaActualizacion) {
        this.setFechaActualizacion(fechaActualizacion);
        return this;
    }

    public void setFechaActualizacion(Instant fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getUsuarioActualizacion() {
        return this.usuarioActualizacion;
    }

    public PagoTransaccion usuarioActualizacion(String usuarioActualizacion) {
        this.setUsuarioActualizacion(usuarioActualizacion);
        return this;
    }

    public void setUsuarioActualizacion(String usuarioActualizacion) {
        this.usuarioActualizacion = usuarioActualizacion;
    }

    public CitaMedica getCita() {
        return this.cita;
    }

    public void setCita(CitaMedica citaMedica) {
        this.cita = citaMedica;
    }

    public PagoTransaccion cita(CitaMedica citaMedica) {
        this.setCita(citaMedica);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PagoTransaccion)) {
            return false;
        }
        return getId() != null && getId().equals(((PagoTransaccion) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "PagoTransaccion{" +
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
            "}";
    }
}
