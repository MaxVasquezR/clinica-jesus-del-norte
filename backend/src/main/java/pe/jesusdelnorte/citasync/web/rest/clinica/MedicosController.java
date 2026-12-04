package pe.jesusdelnorte.citasync.web.rest.clinica;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoRol;
import pe.jesusdelnorte.citasync.service.clinica.MedicoServicio;
import pe.jesusdelnorte.citasync.service.clinica.dto.MedicoDtos.ActualizarMedicoDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.MedicoDtos.CrearMedicoDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.MedicoDtos.HorarioMedicoDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.MedicoDtos.HorarioMedicoResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.MedicoDtos.MedicoResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PagedResult;

/**
 * Médicos y su horario: lectura para todo el personal; registro y cambios solo Administración.
 */
@RestController
@RequestMapping("/api/medicos")
public class MedicosController {

    private final MedicoServicio medicoServicio;

    public MedicosController(MedicoServicio medicoServicio) {
        this.medicoServicio = medicoServicio;
    }

    @GetMapping
    public ApiResponse<PagedResult<MedicoResponseDto>> listar(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size,
        @RequestParam(required = false) Long especialidadId
    ) {
        return ApiResponse.ok(medicoServicio.listar(page, size, especialidadId), "Médicos obtenidos correctamente.");
    }

    @GetMapping("/{id}")
    public ApiResponse<MedicoResponseDto> obtener(@PathVariable Long id) {
        return ApiResponse.ok(medicoServicio.obtenerPorId(id));
    }

    @PostMapping
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ResponseEntity<ApiResponse<MedicoResponseDto>> crear(@Valid @RequestBody CrearMedicoDto dto) {
        MedicoResponseDto data = medicoServicio.crear(dto);
        return ResponseEntity.created(URI.create("/api/medicos/" + data.id())).body(
            ApiResponse.ok(data, "Médico registrado correctamente.")
        );
    }

    @PutMapping("/{id}")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ApiResponse<MedicoResponseDto> actualizar(@PathVariable Long id, @Valid @RequestBody ActualizarMedicoDto dto) {
        return ApiResponse.ok(medicoServicio.actualizar(id, dto), "Médico actualizado correctamente.");
    }

    /** Baja lógica (activo = false). */
    @DeleteMapping("/{id}")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ApiResponse<Map<String, Long>> eliminar(@PathVariable Long id) {
        medicoServicio.eliminar(id);
        return ApiResponse.ok(Map.of("id", id), "Médico dado de baja correctamente.");
    }

    /** Horario semanal del médico. */
    @GetMapping("/{medicoId}/horarios")
    public ApiResponse<List<HorarioMedicoResponseDto>> horarios(@PathVariable Long medicoId) {
        return ApiResponse.ok(medicoServicio.listarHorarios(medicoId));
    }

    @PostMapping("/{medicoId}/horarios")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ResponseEntity<ApiResponse<HorarioMedicoResponseDto>> crearHorario(
        @PathVariable Long medicoId,
        @Valid @RequestBody HorarioMedicoDto dto
    ) {
        HorarioMedicoResponseDto data = medicoServicio.crearHorario(medicoId, dto);
        return ResponseEntity.created(URI.create("/api/medicos/" + medicoId + "/horarios")).body(
            ApiResponse.ok(data, "Horario registrado correctamente.")
        );
    }

    @PutMapping("/{medicoId}/horarios/{horarioId}")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ApiResponse<HorarioMedicoResponseDto> actualizarHorario(
        @PathVariable Long medicoId,
        @PathVariable Long horarioId,
        @Valid @RequestBody HorarioMedicoDto dto
    ) {
        return ApiResponse.ok(medicoServicio.actualizarHorario(medicoId, horarioId, dto), "Horario actualizado correctamente.");
    }

    /** Desactiva un bloque de atención. */
    @DeleteMapping("/{medicoId}/horarios/{horarioId}")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ApiResponse<Map<String, Long>> eliminarHorario(@PathVariable Long medicoId, @PathVariable Long horarioId) {
        medicoServicio.eliminarHorario(medicoId, horarioId);
        return ApiResponse.ok(Map.of("id", horarioId), "Horario desactivado correctamente.");
    }
}
