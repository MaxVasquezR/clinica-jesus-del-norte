namespace ClinicaJesusDelNorte.Web.Models.DTOs;

public class AseguradoraResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public string Nombre { get; set; } = string.Empty;
    public bool Activo { get; set; }
}

public class Cie10ResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public string Codigo { get; set; } = string.Empty;
    public string Descripcion { get; set; } = string.Empty;
    public bool Activo { get; set; }
}
