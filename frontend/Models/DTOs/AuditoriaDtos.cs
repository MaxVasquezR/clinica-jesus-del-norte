namespace ClinicaJesusDelNorte.Web.Models.DTOs;

/// <summary>
/// Campos de auditoría que devuelven todas las respuestas de JHipster, en hora de Lima.
/// </summary>
public abstract class AuditoriaResponseDto
{
    public DateTime FechaCreacion { get; set; }
    public string UsuarioCreacion { get; set; } = string.Empty;
    public DateTime? FechaActualizacion { get; set; }
    public string? UsuarioActualizacion { get; set; }
}
