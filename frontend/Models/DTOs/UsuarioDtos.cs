using ClinicaJesusDelNorte.Web.Models.Enums;

namespace ClinicaJesusDelNorte.Web.Models.DTOs;

public class LoginDto
{
    public string Username { get; set; } = string.Empty;
    public string Contrasena { get; set; } = string.Empty;
}

public class RefreshDto
{
    public string RefreshToken { get; set; } = string.Empty;
}

public class LoginResponseDto
{
    public string Token { get; set; } = string.Empty;
    public string TipoToken { get; set; } = "Bearer";
    public string RefreshToken { get; set; } = string.Empty;
    public DateTime Expira { get; set; }
    public UsuarioResponseDto Usuario { get; set; } = new();
}

public class UsuarioResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public string Username { get; set; } = string.Empty;
    public int RolId { get; set; }
    public TipoRol Rol { get; set; }
    public bool Activo { get; set; }
    public int IntentosFallidos { get; set; }
    public DateTime? BloqueadoHasta { get; set; }
    public DateTime? UltimoAcceso { get; set; }
    public PersonaResponseDto Persona { get; set; } = new();
}

