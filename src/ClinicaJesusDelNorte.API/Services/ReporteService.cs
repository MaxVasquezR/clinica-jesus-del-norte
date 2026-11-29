using ClinicaJesusDelNorte.API.Data;
using ClinicaJesusDelNorte.API.Exceptions;
using ClinicaJesusDelNorte.API.Models.DTOs;
using Microsoft.EntityFrameworkCore;

namespace ClinicaJesusDelNorte.API.Services;

public interface IReporteService
{
    IReadOnlyList<ResumenCitasMedicoDto> CitasPorMedico(DateOnly desde, DateOnly hasta);
}

/// <summary>
/// Reportes que se resuelven en SQL Server con procedimientos almacenados (docs/script-citasync.sql).
/// </summary>
public class ReporteService : IReporteService
{
    private readonly ClinicaDbContext _db;

    public ReporteService(ClinicaDbContext db)
    {
        _db = db;
    }

    public IReadOnlyList<ResumenCitasMedicoDto> CitasPorMedico(DateOnly desde, DateOnly hasta)
    {
        if (hasta < desde)
            throw new BusinessException("La fecha final no puede ser anterior a la inicial.");

        // El rango incluye el día final completo: [desde 00:00, hasta + 1 día 00:00).
        var inicio = desde.ToDateTime(TimeOnly.MinValue);
        var fin = hasta.AddDays(1).ToDateTime(TimeOnly.MinValue);

        return _db.Database
            .SqlQuery<ResumenCitasMedicoDto>($"EXEC dbo.sp_resumen_citas_por_medico @desde = {inicio}, @hasta = {fin}")
            .ToList();
    }
}
