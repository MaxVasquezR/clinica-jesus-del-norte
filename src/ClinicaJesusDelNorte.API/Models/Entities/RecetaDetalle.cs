using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class RecetaDetalle : EntidadAuditable
{
    public int AtencionId { get; set; }

    public string Medicamento { get; set; } = null!;

    public string Dosis { get; set; } = null!;

    public string Frecuencia { get; set; } = null!;

    public int DuracionDias { get; set; }

    public string? Indicaciones { get; set; }

    public virtual AtencionMedica Atencion { get; set; } = null!;
}
