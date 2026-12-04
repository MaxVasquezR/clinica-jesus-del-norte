package pe.jesusdelnorte.citasync.web.rest.clinica;

import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoRol;
import pe.jesusdelnorte.citasync.service.clinica.FlujoClinicoServicio;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.ActualizarAtencionDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.AtencionDiagnosticoResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.AtencionResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.CrearDiagnosticoDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.CrearRecetaDetalleDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.CrearTriajeDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.IniciarAtencionDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.RecetaDetalleResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.TriajeAtencionPagoDtos.TriajeResponseDto;

/**
 * Triaje (Enfermería) y atención médica con diagnósticos y receta (Médico asignado a la cita).
 */
@RestController
@RequestMapping("/api/citas/{citaId}")
public class FlujoClinicoController {

    private final FlujoClinicoServicio flujoClinicoServicio;

    public FlujoClinicoController(FlujoClinicoServicio flujoClinicoServicio) {
        this.flujoClinicoServicio = flujoClinicoServicio;
    }

    /** Registra el triaje; la cita pasa a EnTriaje. */
    @PostMapping("/triaje")
    @RolPermitido(TipoRol.ENFERMERA)
    public ResponseEntity<ApiResponse<TriajeResponseDto>> crearTriaje(@PathVariable Long citaId, @Valid @RequestBody CrearTriajeDto dto) {
        TriajeResponseDto data = flujoClinicoServicio.registrarTriaje(citaId, dto);
        return ResponseEntity.created(URI.create("/api/citas/" + citaId + "/triaje")).body(
            ApiResponse.ok(data, "Triaje registrado correctamente.")
        );
    }

    @GetMapping("/triaje")
    public ApiResponse<TriajeResponseDto> triaje(@PathVariable Long citaId) {
        return ApiResponse.ok(flujoClinicoServicio.obtenerTriaje(citaId));
    }

    /** Inicia la atención; la cita pasa a EnAtencion. */
    @PostMapping("/atencion")
    @RolPermitido(TipoRol.MEDICO)
    public ResponseEntity<ApiResponse<AtencionResponseDto>> iniciarAtencion(
        @PathVariable Long citaId,
        @Valid @RequestBody IniciarAtencionDto dto
    ) {
        AtencionResponseDto data = flujoClinicoServicio.iniciarAtencion(citaId, dto);
        return ResponseEntity.created(URI.create("/api/citas/" + citaId + "/atencion")).body(
            ApiResponse.ok(data, "Atención iniciada correctamente.")
        );
    }

    /** Atención con sus diagnósticos y receta. */
    @GetMapping("/atencion")
    @RolPermitido({ TipoRol.ENFERMERA, TipoRol.MEDICO })
    public ApiResponse<AtencionResponseDto> atencion(@PathVariable Long citaId) {
        return ApiResponse.ok(flujoClinicoServicio.obtenerAtencion(citaId));
    }

    /** Guarda la evolución y el tratamiento; con estado Completada la cita queda Finalizada. */
    @PutMapping("/atencion")
    @RolPermitido(TipoRol.MEDICO)
    public ApiResponse<AtencionResponseDto> actualizarAtencion(@PathVariable Long citaId, @Valid @RequestBody ActualizarAtencionDto dto) {
        return ApiResponse.ok(flujoClinicoServicio.actualizarAtencion(citaId, dto), "Atención actualizada correctamente.");
    }

    /** Agrega un diagnóstico CIE-10. El primero queda como principal. */
    @PostMapping("/atencion/diagnosticos")
    @RolPermitido(TipoRol.MEDICO)
    public ResponseEntity<ApiResponse<AtencionDiagnosticoResponseDto>> agregarDiagnostico(
        @PathVariable Long citaId,
        @Valid @RequestBody CrearDiagnosticoDto dto
    ) {
        AtencionDiagnosticoResponseDto data = flujoClinicoServicio.agregarDiagnostico(citaId, dto);
        return ResponseEntity.created(URI.create("/api/citas/" + citaId + "/atencion")).body(
            ApiResponse.ok(data, "Diagnóstico registrado correctamente.")
        );
    }

    /** Marca un diagnóstico como principal y desmarca el anterior. */
    @PatchMapping("/atencion/diagnosticos/{diagnosticoId}/principal")
    @RolPermitido(TipoRol.MEDICO)
    public ApiResponse<AtencionDiagnosticoResponseDto> marcarPrincipal(@PathVariable Long citaId, @PathVariable Long diagnosticoId) {
        return ApiResponse.ok(flujoClinicoServicio.marcarPrincipal(citaId, diagnosticoId), "Diagnóstico principal actualizado.");
    }

    /** Agrega un medicamento a la receta. */
    @PostMapping("/atencion/receta")
    @RolPermitido(TipoRol.MEDICO)
    public ResponseEntity<ApiResponse<RecetaDetalleResponseDto>> agregarReceta(
        @PathVariable Long citaId,
        @Valid @RequestBody CrearRecetaDetalleDto dto
    ) {
        RecetaDetalleResponseDto data = flujoClinicoServicio.agregarReceta(citaId, dto);
        return ResponseEntity.created(URI.create("/api/citas/" + citaId + "/atencion")).body(
            ApiResponse.ok(data, "Medicamento agregado a la receta.")
        );
    }
}
