using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class Aseguradora : EntidadAuditable
{
    public string Nombre { get; set; } = null!;

    public bool Activo { get; set; }

    public virtual ICollection<Paciente> Paciente { get; set; } = new List<Paciente>();
}
