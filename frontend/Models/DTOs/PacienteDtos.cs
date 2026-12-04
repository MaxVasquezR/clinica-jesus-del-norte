using ClinicaJesusDelNorte.Web.Models.Enums;

namespace ClinicaJesusDelNorte.Web.Models.DTOs;

public class CrearPacienteDto
{
    public DatosPersonaDto Persona { get; set; } = new();
    public int? AseguradoraId { get; set; }
    public string? NumeroPoliza { get; set; }
    public string? Alergias { get; set; }
    public bool Activo { get; set; } = true;
}

public class PacienteResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public string CodigoPaciente { get; set; } = string.Empty;
    public int? AseguradoraId { get; set; }
    public string? AseguradoraNombre { get; set; }
    public string? NumeroPoliza { get; set; }
    public string? Alergias { get; set; }
    public bool Activo { get; set; }
    public PersonaResponseDto Persona { get; set; } = new();
}
