using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class Medico : EntidadAuditable
{
    public int PersonaId { get; set; }

    public string CodigoColegiatura { get; set; } = null!;

    public string? Rne { get; set; }

    public bool Activo { get; set; }

    public virtual ICollection<CitaMedica> CitaMedica { get; set; } = new List<CitaMedica>();

    public virtual ICollection<HorarioMedico> HorarioMedico { get; set; } = new List<HorarioMedico>();

    public virtual ICollection<MedicoEspecialidad> MedicoEspecialidad { get; set; } = new List<MedicoEspecialidad>();

    public virtual Persona Persona { get; set; } = null!;
}
