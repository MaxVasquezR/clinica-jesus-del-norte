using ClinicaJesusDelNorte.Web.Models.Enums;

namespace ClinicaJesusDelNorte.Web.Models.DTOs;

/// <summary>
/// Datos de persona que se pueden corregir. El documento no cambia después del registro.
/// </summary>
public class ActualizarPersonaDto
{
    public string Nombres { get; set; } = string.Empty;
    public string Apellidos { get; set; } = string.Empty;
    public DateTime? FechaNacimiento { get; set; }
    public Sexo? Sexo { get; set; }
    public string? Telefono { get; set; }
    public string? Email { get; set; }
    public string? Direccion { get; set; }
}

/// <summary>
/// Datos de persona para un registro nuevo. Si el documento ya existe, se reutiliza esa persona.
/// </summary>
public class DatosPersonaDto : ActualizarPersonaDto
{
    public TipoDocumento TipoDocumento { get; set; }
    public string NumeroDocumento { get; set; } = string.Empty;
}

public class PersonaResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public TipoDocumento TipoDocumento { get; set; }
    public string NumeroDocumento { get; set; } = string.Empty;
    public string Nombres { get; set; } = string.Empty;
    public string Apellidos { get; set; } = string.Empty;
    public string NombreCompleto { get; set; } = string.Empty;
    public DateTime? FechaNacimiento { get; set; }
    public Sexo? Sexo { get; set; }
    public string? Telefono { get; set; }
    public string? Email { get; set; }
    public string? Direccion { get; set; }
}
