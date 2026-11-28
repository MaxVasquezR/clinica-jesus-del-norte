using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Data.Scaffold;

public partial class Usuario
{
    public int Id { get; set; }

    public int PersonaId { get; set; }

    public int RolId { get; set; }

    public string Username { get; set; } = null!;

    public string ContrasenaHash { get; set; } = null!;

    public bool Activo { get; set; }

    public int IntentosFallidos { get; set; }

    public DateTime? BloqueadoHasta { get; set; }

    public DateTime? UltimoAcceso { get; set; }

    public string? RefreshTokenHash { get; set; }

    public DateTime? RefreshTokenExpira { get; set; }

    public DateTime FechaCreacion { get; set; }

    public string UsuarioCreacion { get; set; } = null!;

    public DateTime? FechaActualizacion { get; set; }

    public string? UsuarioActualizacion { get; set; }

    public virtual Persona Persona { get; set; } = null!;

    public virtual Rol Rol { get; set; } = null!;
}
