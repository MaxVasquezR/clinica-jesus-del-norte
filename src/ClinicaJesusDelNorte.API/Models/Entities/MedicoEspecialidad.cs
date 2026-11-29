using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class MedicoEspecialidad : EntidadAuditable
{
    public int MedicoId { get; set; }

    public int EspecialidadId { get; set; }

    public bool Activo { get; set; }

    public virtual Especialidad Especialidad { get; set; } = null!;

    public virtual Medico Medico { get; set; } = null!;
}
