package pe.jesusdelnorte.citasync.web.rest.clinica;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoRol;
import pe.jesusdelnorte.citasync.service.clinica.PagoServicio;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.CambiarEstadoPagoDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.CrearPagoDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.PagoResponseDto;

/**
 * Pagos de una cita. Registrar, anular o reembolsar: Caja.
 */
@RestController
@RequestMapping("/api/citas/{citaId}/pagos")
public class PagosController {

    private final PagoServicio pagoServicio;

    public PagosController(PagoServicio pagoServicio) {
        this.pagoServicio = pagoServicio;
    }

    /** Pagos de la cita, incluidos los anulados. */
    @GetMapping
    @RolPermitido({ TipoRol.ADMINISTRADOR, TipoRol.RECEPCIONISTA, TipoRol.CAJERO })
    public ApiResponse<List<PagoResponseDto>> listar(@PathVariable Long citaId) {
        return ApiResponse.ok(pagoServicio.listar(citaId));
    }

    /** Registra un pago con su comprobante. Solo un pago Pagado vigente por cita. */
    @PostMapping
    @RolPermitido(TipoRol.CAJERO)
    public ResponseEntity<ApiResponse<PagoResponseDto>> registrar(@PathVariable Long citaId, @Valid @RequestBody CrearPagoDto dto) {
        PagoResponseDto data = pagoServicio.registrar(citaId, dto);
        return ResponseEntity.created(URI.create("/api/citas/" + citaId + "/pagos")).body(
            ApiResponse.ok(data, "Pago registrado correctamente.")
        );
    }

    /** Anula o reembolsa un pago, con motivo. */
    @PatchMapping("/{pagoId}/estado")
    @RolPermitido(TipoRol.CAJERO)
    public ApiResponse<PagoResponseDto> cambiarEstado(
        @PathVariable Long citaId,
        @PathVariable Long pagoId,
        @Valid @RequestBody CambiarEstadoPagoDto dto
    ) {
        return ApiResponse.ok(pagoServicio.cambiarEstado(citaId, pagoId, dto), "Estado del pago actualizado.");
    }
}
