using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class Usuario : EntidadAuditable
{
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

    public virtual Persona Persona { get; set; } = null!;

    public virtual Rol Rol { get; set; } = null!;
}
