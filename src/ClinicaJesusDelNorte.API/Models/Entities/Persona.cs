using System;
using System.Collections.Generic;
using ClinicaJesusDelNorte.API.Models.Enums;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class Persona : EntidadAuditable
{
    public TipoDocumento TipoDocumento { get; set; }

    public string NumeroDocumento { get; set; } = null!;

    public string Nombres { get; set; } = null!;

    public string Apellidos { get; set; } = null!;

    public DateOnly? FechaNacimiento { get; set; }

    public Sexo? Sexo { get; set; }

    public string? Telefono { get; set; }

    public string? Email { get; set; }

    public string? Direccion { get; set; }

    public virtual Medico? Medico { get; set; }

    public virtual Paciente? Paciente { get; set; }

    public virtual Usuario? Usuario { get; set; }
}
