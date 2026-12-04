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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoRol;
import pe.jesusdelnorte.citasync.service.clinica.CatalogoServicio;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.ActualizarCie10Dto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.ActualizarEspecialidadDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.AseguradoraDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.AseguradoraResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.Cie10ResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.CrearCie10Dto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.CrearEspecialidadDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.CatalogoDtos.EspecialidadResponseDto;
import pe.jesusdelnorte.citasync.service.clinica.dto.PagedResult;

/**
 * Especialidades, aseguradoras y diagnósticos CIE-10: lectura para todo el personal; cambios solo Administración.
 */
@RestController
public class CatalogosController {

    private final CatalogoServicio catalogoServicio;

    public CatalogosController(CatalogoServicio catalogoServicio) {
        this.catalogoServicio = catalogoServicio;
    }

    // ---------- Especialidades ----------

    @GetMapping("/api/especialidades")
    public ApiResponse<PagedResult<EspecialidadResponseDto>> listarEspecialidades(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size
    ) {
        return ApiResponse.ok(catalogoServicio.listarEspecialidades(page, size), "Especialidades obtenidas correctamente.");
    }

    @GetMapping("/api/especialidades/{id}")
    public ApiResponse<EspecialidadResponseDto> obtenerEspecialidad(@PathVariable Long id) {
        return ApiResponse.ok(catalogoServicio.obtenerEspecialidad(id));
    }

    @PostMapping("/api/especialidades")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ResponseEntity<ApiResponse<EspecialidadResponseDto>> crearEspecialidad(@Valid @RequestBody CrearEspecialidadDto dto) {
        EspecialidadResponseDto data = catalogoServicio.crearEspecialidad(dto);
        return ResponseEntity.created(URI.create("/api/especialidades/" + data.id())).body(
            ApiResponse.ok(data, "Especialidad registrada correctamente.")
        );
    }

    /** Cambia nombre, descripción o tarifa. Las citas ya reservadas conservan su precio. */
    @PutMapping("/api/especialidades/{id}")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ApiResponse<EspecialidadResponseDto> actualizarEspecialidad(
        @PathVariable Long id,
        @Valid @RequestBody ActualizarEspecialidadDto dto
    ) {
        return ApiResponse.ok(catalogoServicio.actualizarEspecialidad(id, dto), "Especialidad actualizada correctamente.");
    }

    @DeleteMapping("/api/especialidades/{id}")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ApiResponse<Map<String, Long>> eliminarEspecialidad(@PathVariable Long id) {
        catalogoServicio.eliminarEspecialidad(id);
        return ApiResponse.ok(Map.of("id", id), "Especialidad dada de baja correctamente.");
    }

    // ---------- Aseguradoras ----------

    @GetMapping("/api/aseguradoras")
    public ApiResponse<PagedResult<AseguradoraResponseDto>> listarAseguradoras(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size
    ) {
        return ApiResponse.ok(catalogoServicio.listarAseguradoras(page, size), "Aseguradoras obtenidas correctamente.");
    }

    @GetMapping("/api/aseguradoras/{id}")
    public ApiResponse<AseguradoraResponseDto> obtenerAseguradora(@PathVariable Long id) {
        return ApiResponse.ok(catalogoServicio.obtenerAseguradora(id));
    }

    @PostMapping("/api/aseguradoras")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ResponseEntity<ApiResponse<AseguradoraResponseDto>> crearAseguradora(@Valid @RequestBody AseguradoraDto dto) {
        AseguradoraResponseDto data = catalogoServicio.crearAseguradora(dto);
        return ResponseEntity.created(URI.create("/api/aseguradoras/" + data.id())).body(
            ApiResponse.ok(data, "Aseguradora registrada correctamente.")
        );
    }

    @PutMapping("/api/aseguradoras/{id}")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ApiResponse<AseguradoraResponseDto> actualizarAseguradora(@PathVariable Long id, @Valid @RequestBody AseguradoraDto dto) {
        return ApiResponse.ok(catalogoServicio.actualizarAseguradora(id, dto), "Aseguradora actualizada correctamente.");
    }

    @DeleteMapping("/api/aseguradoras/{id}")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ApiResponse<Map<String, Long>> eliminarAseguradora(@PathVariable Long id) {
        catalogoServicio.eliminarAseguradora(id);
        return ApiResponse.ok(Map.of("id", id), "Aseguradora dada de baja correctamente.");
    }

    // ---------- Diagnósticos CIE-10 ----------

    /** Lista o busca por código o descripción (buscar=hiper). */
    @GetMapping("/api/cie10")
    public ApiResponse<PagedResult<Cie10ResponseDto>> listarCie10(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "20") int size,
        @RequestParam(required = false) String buscar
    ) {
        return ApiResponse.ok(catalogoServicio.listarCie10(page, size, buscar), "Diagnósticos cie-10 obtenidos correctamente.");
    }

    @GetMapping("/api/cie10/{id}")
    public ApiResponse<Cie10ResponseDto> obtenerCie10(@PathVariable Long id) {
        return ApiResponse.ok(catalogoServicio.obtenerCie10(id));
    }

    @PostMapping("/api/cie10")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ResponseEntity<ApiResponse<Cie10ResponseDto>> crearCie10(@Valid @RequestBody CrearCie10Dto dto) {
        Cie10ResponseDto data = catalogoServicio.crearCie10(dto);
        return ResponseEntity.created(URI.create("/api/cie10/" + data.id())).body(
            ApiResponse.ok(data, "Diagnóstico cie-10 registrado correctamente.")
        );
    }

    @PutMapping("/api/cie10/{id}")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ApiResponse<Cie10ResponseDto> actualizarCie10(@PathVariable Long id, @Valid @RequestBody ActualizarCie10Dto dto) {
        return ApiResponse.ok(catalogoServicio.actualizarCie10(id, dto), "Diagnóstico cie-10 actualizado correctamente.");
    }

    @DeleteMapping("/api/cie10/{id}")
    @RolPermitido(TipoRol.ADMINISTRADOR)
    public ApiResponse<Map<String, Long>> eliminarCie10(@PathVariable Long id) {
        catalogoServicio.eliminarCie10(id);
        return ApiResponse.ok(Map.of("id", id), "Diagnóstico cie-10 dado de baja correctamente.");
    }
}
