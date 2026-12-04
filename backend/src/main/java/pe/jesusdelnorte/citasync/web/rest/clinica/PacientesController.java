package pe.jesusdelnorte.citasync.web.rest.clinica;

import jakarta.validation.Valid;
import java.net.URI;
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
import pe.jesusdelnorte.citasync.service.clinica.PacienteServicio;
import pe.jesusdelnorte.citasync.service.clinica.dto.PacienteDtos.ActualizarPacienteDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PacienteDtos.CrearPacienteDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PacienteDtos.PacienteResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PagedResult;

/**
 * Pacientes: lectura para todo el personal; registro y cambios solo Recepción.
 */
@RestController
@RequestMapping("/api/pacientes")
public class PacientesController {

    private final PacienteServicio pacienteServicio;

    public PacientesController(PacienteServicio pacienteServicio) {
        this.pacienteServicio = pacienteServicio;
    }

    @GetMapping
    public ApiResponse<PagedResult<PacienteResponseDto>> listar(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size
    ) {
        return ApiResponse.ok(pacienteServicio.listar(page, size), "Pacientes obtenidos correctamente.");
    }

    @GetMapping("/{id}")
    public ApiResponse<PacienteResponseDto> obtener(@PathVariable Long id) {
        return ApiResponse.ok(pacienteServicio.obtenerPorId(id));
    }

    /** Registra un paciente. Si la persona ya existe por documento, se reutiliza. */
    @PostMapping
    @RolPermitido(TipoRol.RECEPCIONISTA)
    public ResponseEntity<ApiResponse<PacienteResponseDto>> crear(@Valid @RequestBody CrearPacienteDto dto) {
        PacienteResponseDto data = pacienteServicio.crear(dto);
        return ResponseEntity.created(URI.create("/api/pacientes/" + data.id())).body(
            ApiResponse.ok(data, "Paciente registrado correctamente.")
        );
    }

    @PutMapping("/{id}")
    @RolPermitido(TipoRol.RECEPCIONISTA)
    public ApiResponse<PacienteResponseDto> actualizar(@PathVariable Long id, @Valid @RequestBody ActualizarPacienteDto dto) {
        return ApiResponse.ok(pacienteServicio.actualizar(id, dto), "Paciente actualizado correctamente.");
    }

    /** Baja lógica (activo = false). */
    @DeleteMapping("/{id}")
    @RolPermitido(TipoRol.RECEPCIONISTA)
    public ApiResponse<Map<String, Long>> eliminar(@PathVariable Long id) {
        pacienteServicio.eliminar(id);
        return ApiResponse.ok(Map.of("id", id), "Paciente dado de baja correctamente.");
    }
}
