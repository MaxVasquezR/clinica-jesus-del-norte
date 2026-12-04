package pe.jesusdelnorte.citasync.web.rest.clinica;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pe.jesusdelnorte.citasync.domain.enumeration.TipoRol;
import pe.jesusdelnorte.citasync.service.clinica.Horas;
import pe.jesusdelnorte.citasync.service.clinica.ReporteServicio;
import pe.jesusdelnorte.citasync.service.clinica.dto.ResumenCitasMedicoDto;

/**
 * Reportes de gestión. Solo Administración.
 */
@RestController
@RequestMapping("/api/reportes")
@RolPermitido(TipoRol.ADMINISTRADOR)
public class ReportesController {

    private static final DateTimeFormatter DD_MM_YYYY = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final ReporteServicio reporteServicio;

    public ReportesController(ReporteServicio reporteServicio) {
        this.reporteServicio = reporteServicio;
    }

    /** Citas e ingresos por médico en un rango de fechas. Sin fechas, toma el mes actual. */
    @GetMapping("/citas-por-medico")
    public ApiResponse<List<ResumenCitasMedicoDto>> citasPorMedico(
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta
    ) {
        LocalDate inicio = desde != null ? desde : Horas.hoy().withDayOfMonth(1);
        LocalDate fin = hasta != null ? hasta : inicio.plusMonths(1).minusDays(1);
        return ApiResponse.ok(
            reporteServicio.citasPorMedico(inicio, fin),
            "Resumen de citas del " + inicio.format(DD_MM_YYYY) + " al " + fin.format(DD_MM_YYYY) + "."
        );
    }
}
