using ClinicaJesusDelNorte.API.Models.Common;
using ClinicaJesusDelNorte.API.Models.DTOs;
using ClinicaJesusDelNorte.API.Seguridad;
using ClinicaJesusDelNorte.API.Services;
using Microsoft.AspNetCore.Authorization;
using Microsoft.AspNetCore.Mvc;

namespace ClinicaJesusDelNorte.API.Controllers;

/// <summary>
/// Reportes de gestión. Solo Administrador.
/// </summary>
[ApiController]
[Route("api/reportes")]
[Produces("application/json")]
[Authorize]
[FiltroRol(Roles.Administrador)]
public class ReportesController : ControllerBase
{
    private readonly IReporteService _service;

    public ReportesController(IReporteService service)
    {
        _service = service;
    }

    /// <summary>
    /// Citas e ingresos por médico en un rango de fechas. Ejecuta el procedimiento almacenado
    /// dbo.sp_resumen_citas_por_medico. Sin fechas, toma el mes actual.
    /// </summary>
    [HttpGet("citas-por-medico")]
    [ProducesResponseType(typeof(ApiResponse<IReadOnlyList<ResumenCitasMedicoDto>>), StatusCodes.Status200OK)]
    [ProducesResponseType(typeof(ApiResponse<object>), StatusCodes.Status401Unauthorized)]
    [ProducesResponseType(typeof(ApiResponse<object>), StatusCodes.Status403Forbidden)]
    [ProducesResponseType(typeof(ApiResponse<object>), StatusCodes.Status422UnprocessableEntity)]
    public ActionResult<ApiResponse<IReadOnlyList<ResumenCitasMedicoDto>>> CitasPorMedico(
        [FromQuery] DateOnly? desde,
        [FromQuery] DateOnly? hasta)
    {
        var hoy = DateOnly.FromDateTime(DateTime.Today);
        var inicio = desde ?? new DateOnly(hoy.Year, hoy.Month, 1);
        var fin = hasta ?? inicio.AddMonths(1).AddDays(-1);

        var data = _service.CitasPorMedico(inicio, fin);
        return Ok(ApiResponse<IReadOnlyList<ResumenCitasMedicoDto>>.Ok(data, $"Resumen de citas del {inicio:dd/MM/yyyy} al {fin:dd/MM/yyyy}."));
    }
}
