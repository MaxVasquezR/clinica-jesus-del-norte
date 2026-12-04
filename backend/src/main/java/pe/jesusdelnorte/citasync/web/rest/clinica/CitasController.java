package pe.jesusdelnorte.citasync.web.rest.clinica;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.jesusdelnorte.citasync.domain.enumeration.EstadoCita;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoRol;
import pe.jesusdelnorte.citasync.service.clinica.CitaServicio;
import pe.jesusdelnorte.citasync.service.clinica.dto.CitaDtos.ActualizarCitaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CitaDtos.CambiarEstadoCitaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CitaDtos.CancelarCitaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CitaDtos.CitaResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CitaDtos.CrearCitaDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CitaDtos.HistorialCitaResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PagedResult;

/**
 * Agenda de citas. Reservar, reprogramar, confirmar, marcar llegada y cancelar: Recepción.
 */
@RestController
@RequestMapping("/api/citas")
public class CitasController {

    private final CitaServicio citaServicio;

    public CitasController(CitaServicio citaServicio) {
        this.citaServicio = citaServicio;
    }

    /** Lista citas con filtros y paginación, de la más reciente a la más antigua. */
    @GetMapping
    public ApiResponse<PagedResult<CitaResponseDto>> listar(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size,
        @RequestParam(required = false) EstadoCita estado,
        @RequestParam(required = false) Long medicoId,
        @RequestParam(required = false) Long pacienteId
    ) {
        return ApiResponse.ok(citaServicio.listar(page, size, estado, medicoId, pacienteId), "Citas obtenidas correctamente.");
    }

    @GetMapping("/{id}")
    public ApiResponse<CitaResponseDto> obtener(@PathVariable Long id) {
        return ApiResponse.ok(citaServicio.obtenerPorId(id));
    }

    /** Historial de estados: qué cambió, cuándo y quién lo hizo. */
    @GetMapping("/{id}/historial")
    public ApiResponse<List<HistorialCitaResponseDto>> historial(@PathVariable Long id) {
        return ApiResponse.ok(citaServicio.historial(id));
    }

    /** Reserva una cita (estado Solicitada) dentro del horario del médico. */
    @PostMapping
    @RolPermitido(TipoRol.RECEPCIONISTA)
    public ResponseEntity<ApiResponse<CitaResponseDto>> crear(@Valid @RequestBody CrearCitaDto dto) {
        CitaResponseDto data = citaServicio.crear(dto);
        return ResponseEntity.created(URI.create("/api/citas/" + data.id())).body(ApiResponse.ok(data, "Cita registrada correctamente."));
    }

    /** Reprograma la cita o corrige el motivo, antes de la llegada del paciente. */
    @PutMapping("/{id}")
    @RolPermitido(TipoRol.RECEPCIONISTA)
    public ApiResponse<CitaResponseDto> actualizar(@PathVariable Long id, @Valid @RequestBody ActualizarCitaDto dto) {
        return ApiResponse.ok(citaServicio.actualizar(id, dto), "Cita actualizada correctamente.");
    }

    /** Confirma, marca NoAsistio o cancela. Los demás estados los asigna el flujo clínico. */
    @PatchMapping("/{id}/estado")
    @RolPermitido(TipoRol.RECEPCIONISTA)
    public ApiResponse<CitaResponseDto> cambiarEstado(@PathVariable Long id, @Valid @RequestBody CambiarEstadoCitaDto dto) {
        return ApiResponse.ok(citaServicio.cambiarEstado(id, dto), "Estado de la cita actualizado.");
    }

    /** Registra la llegada del paciente; la cita pasa a la cola de triaje. */
    @PatchMapping("/{id}/llegada")
    @RolPermitido(TipoRol.RECEPCIONISTA)
    public ApiResponse<CitaResponseDto> registrarLlegada(@PathVariable Long id) {
        return ApiResponse.ok(citaServicio.registrarLlegada(id), "Llegada registrada correctamente.");
    }

    /** Cancela una cita registrando la observación de anulación. */
    @DeleteMapping("/{id}")
    @RolPermitido(TipoRol.RECEPCIONISTA)
    public ApiResponse<CitaResponseDto> cancelar(@PathVariable Long id, @Valid @RequestBody CancelarCitaDto dto) {
        return ApiResponse.ok(citaServicio.cancelar(id, dto), "Cita cancelada correctamente.");
    }
}
