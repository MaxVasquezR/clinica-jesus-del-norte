namespace ClinicaJesusDelNorte.API.Models.DTOs;

/// <summary>
/// Fila del procedimiento almacenado dbo.sp_resumen_citas_por_medico.
/// Los nombres coinciden con las columnas que devuelve el procedimiento.
/// </summary>
public class ResumenCitasMedicoDto
{
    public int MedicoId { get; set; }
    public string Medico { get; set; } = string.Empty;
    public string CodigoColegiatura { get; set; } = string.Empty;
    public int TotalCitas { get; set; }
    public int Finalizadas { get; set; }
    public int Canceladas { get; set; }
    public int NoAsistio { get; set; }
    public decimal Recaudado { get; set; }
}
