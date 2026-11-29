using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class AtencionDiagnostico : EntidadAuditable
{
    public int AtencionId { get; set; }

    public int Cie10Id { get; set; }

    public bool Principal { get; set; }

    public string? Observacion { get; set; }

    public virtual AtencionMedica Atencion { get; set; } = null!;

    public virtual Cie10 Cie10 { get; set; } = null!;
}
