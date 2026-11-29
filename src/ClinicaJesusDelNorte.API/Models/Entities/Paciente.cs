using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class Paciente : EntidadAuditable
{
    public int PersonaId { get; set; }

    public string CodigoPaciente { get; set; } = null!;

    public int? AseguradoraId { get; set; }

    public string? NumeroPoliza { get; set; }

    public string? Alergias { get; set; }

    public bool Activo { get; set; }

    public virtual Aseguradora? Aseguradora { get; set; }

    public virtual ICollection<CitaMedica> CitaMedica { get; set; } = new List<CitaMedica>();

    public virtual Persona Persona { get; set; } = null!;
}
