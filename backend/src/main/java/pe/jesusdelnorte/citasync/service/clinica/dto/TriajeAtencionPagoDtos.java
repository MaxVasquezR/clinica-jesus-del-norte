package pe.jesusdelnorte.citasync.service.clinica.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoAtencion;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoPago;
import pe.jesusdelnorte.citasync.domain.enumeration.MetodoPago;
import pe.jesusdelnorte.citasync.domain.enumeration.PrioridadTriaje;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoComprobante;

/**
 * Triaje (Enfermería), atención con diagnósticos y receta (Médico) y pagos (Caja).
 */
public final class TriajeAtencionPagoDtos {

    private TriajeAtencionPagoDtos() {}

    public record CrearTriajeDto(
        @Size(max = 500, message = Mensajes.LONGITUD_MAXIMA) String sintomas,
        @Size(max = 20, message = Mensajes.LONGITUD_MAXIMA)
        @Pattern(regexp = "^([0-9]{2,3}/[0-9]{2,3})?$", message = "El campo %s debe tener el formato 120/80.")
        String presionArterial,
        @Min(value = 30, message = "El campo %s debe estar entre 30 y 250.")
        @Max(value = 250, message = "El campo %s debe estar entre 30 y 250.")
        Integer frecuenciaCardiaca,
        @Min(value = 5, message = "El campo %s debe estar entre 5 y 70.")
        @Max(value = 70, message = "El campo %s debe estar entre 5 y 70.")
        Integer frecuenciaRespiratoria,
        @Min(value = 0, message = "El campo %s debe estar entre 0 y 100.")
        @Max(value = 100, message = "El campo %s debe estar entre 0 y 100.")
        Integer saturacionOxigeno,
        @DecimalMin(value = "30", message = "El campo %s debe estar entre 30 y 45.")
        @DecimalMax(value = "45", message = "El campo %s debe estar entre 30 y 45.")
        BigDecimal temperatura,
        @DecimalMin(value = "1", message = "El campo %s debe estar entre 1 y 300.")
        @DecimalMax(value = "300", message = "El campo %s debe estar entre 1 y 300.")
        BigDecimal pesoKg,
        @DecimalMin(value = "30", message = "El campo %s debe estar entre 30 y 250.")
        @DecimalMax(value = "250", message = "El campo %s debe estar entre 30 y 250.")
        BigDecimal tallaCm,
        @NotNull(message = Mensajes.OBLIGATORIO) PrioridadTriaje prioridad
    ) {
        public CrearTriajeDto {
            prioridad = prioridad == null ? PrioridadTriaje.MEDIA : prioridad;
        }
    }

    public record TriajeResponseDto(
        Long id,
        Long citaId,
        LocalDateTime fechaHoraTriaje,
        String sintomas,
        String presionArterial,
        Integer frecuenciaCardiaca,
        Integer frecuenciaRespiratoria,
        Integer saturacionOxigeno,
        BigDecimal temperatura,
        BigDecimal pesoKg,
        BigDecimal tallaCm,
        PrioridadTriaje prioridad,
        @JsonUnwrapped Auditoria auditoria
    ) {}

    public record IniciarAtencionDto(
        @Size(max = 1000, message = Mensajes.LONGITUD_MAXIMA) String evolucion,
        @Size(max = 1000, message = Mensajes.LONGITUD_MAXIMA) String tratamiento
    ) {}

    public record ActualizarAtencionDto(
        @Size(max = 1000, message = Mensajes.LONGITUD_MAXIMA) String evolucion,
        @Size(max = 1000, message = Mensajes.LONGITUD_MAXIMA) String tratamiento,
        @NotNull(message = Mensajes.OBLIGATORIO) EstadoAtencion estado
    ) {
        public ActualizarAtencionDto {
            estado = estado == null ? EstadoAtencion.EN_CURSO : estado;
        }
    }

    public record AtencionResponseDto(
        Long id,
        Long citaId,
        LocalDateTime fechaHoraInicio,
        LocalDateTime fechaHoraFin,
        String evolucion,
        String tratamiento,
        EstadoAtencion estado,
        List<AtencionDiagnosticoResponseDto> diagnosticos,
        List<RecetaDetalleResponseDto> receta,
        @JsonUnwrapped Auditoria auditoria
    ) {}

    public record CrearDiagnosticoDto(
        @NotNull(message = "Debe indicar un diagnóstico CIE-10 válido.")
        @Min(value = 1, message = "Debe indicar un diagnóstico CIE-10 válido.")
        Long cie10Id,
        Boolean principal,
        @Size(max = 500, message = Mensajes.LONGITUD_MAXIMA) String observacion
    ) {
        public CrearDiagnosticoDto {
            principal = principal != null && principal;
        }
    }

    public record AtencionDiagnosticoResponseDto(
        Long id,
        Long atencionId,
        Long cie10Id,
        String codigo,
        String descripcion,
        boolean principal,
        String observacion,
        @JsonUnwrapped Auditoria auditoria
    ) {}

    public record CrearRecetaDetalleDto(
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(max = 150, message = Mensajes.LONGITUD_MAXIMA) String medicamento,
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(max = 50, message = Mensajes.LONGITUD_MAXIMA) String dosis,
        @NotBlank(message = Mensajes.OBLIGATORIO) @Size(max = 50, message = Mensajes.LONGITUD_MAXIMA) String frecuencia,
        @Min(value = 1, message = "El campo %s debe estar entre 1 y 365.")
        @Max(value = 365, message = "El campo %s debe estar entre 1 y 365.")
        Integer duracionDias,
        @Size(max = 500, message = Mensajes.LONGITUD_MAXIMA) String indicaciones
    ) {
        public CrearRecetaDetalleDto {
            duracionDias = duracionDias == null ? 0 : duracionDias;
        }
    }

    public record RecetaDetalleResponseDto(
        Long id,
        Long atencionId,
        String medicamento,
        String dosis,
        String frecuencia,
        int duracionDias,
        String indicaciones,
        @JsonUnwrapped Auditoria auditoria
    ) {}

    public record CrearPagoDto(
        @DecimalMin(value = "0.01", message = "El monto debe ser mayor a 0.")
        @DecimalMax(value = "99999.99", message = "El monto debe ser mayor a 0.")
        BigDecimal montoTotal,
        @NotNull(message = Mensajes.OBLIGATORIO) MetodoPago metodoPago,
        @Size(max = 40, message = Mensajes.LONGITUD_MAXIMA) String numeroOperacion,
        TipoComprobante tipoComprobante,
        @Pattern(
            regexp = "^((10|15|17|20)[0-9]{9})?$",
            message = "El campo %s debe ser un RUC de 11 dígitos que empiece en 10, 15, 17 o 20."
        )
        String rucCliente,
        @Size(max = 150, message = Mensajes.LONGITUD_MAXIMA) String razonSocialCliente
    ) {
        public CrearPagoDto {
            montoTotal = montoTotal == null ? BigDecimal.ZERO : montoTotal;
            tipoComprobante = tipoComprobante == null ? TipoComprobante.BOLETA : tipoComprobante;
        }

        @JsonIgnore
        @AssertTrue(message = "El número de operación es obligatorio salvo en pagos en efectivo.")
        public boolean isOperacionIndicada() {
            return metodoPago == null || metodoPago == MetodoPago.EFECTIVO || !vacio(numeroOperacion);
        }

        @JsonIgnore
        @AssertTrue(message = "El RUC del cliente es obligatorio en una factura.")
        public boolean isRucIndicado() {
            return tipoComprobante != TipoComprobante.FACTURA || !vacio(rucCliente);
        }

        @JsonIgnore
        @AssertTrue(message = "La razón social del cliente es obligatoria en una factura.")
        public boolean isRazonSocialIndicada() {
            return tipoComprobante != TipoComprobante.FACTURA || !vacio(razonSocialCliente);
        }

        private static boolean vacio(String valor) {
            return valor == null || valor.isBlank();
        }
    }

    /** Anula o reembolsa un pago. Ambos exigen motivo. */
    public record CambiarEstadoPagoDto(
        @NotNull(message = Mensajes.OBLIGATORIO) EstadoPago estado,
        @NotBlank(message = "El motivo es obligatorio.") @Size(min = 5, max = 300, message = Mensajes.LONGITUD_RANGO) String motivo
    ) {}

    public record PagoResponseDto(
        Long id,
        Long citaId,
        String codigoTransaccion,
        BigDecimal montoTotal,
        MetodoPago metodoPago,
        EstadoPago estadoPago,
        String numeroOperacion,
        TipoComprobante tipoComprobante,
        String numeroComprobante,
        String rucCliente,
        String razonSocialCliente,
        String motivoAnulacion,
        LocalDateTime fechaHoraPago,
        @JsonUnwrapped Auditoria auditoria
    ) {}
}
