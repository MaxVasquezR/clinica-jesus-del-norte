using System;
using System.Collections.Generic;
using ClinicaJesusDelNorte.API.Models.Enums;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class AtencionMedica : EntidadAuditable
{
    public int CitaId { get; set; }

    public DateTime FechaHoraInicio { get; set; }

    public DateTime? FechaHoraFin { get; set; }

    public string? Evolucion { get; set; }

    public string? Tratamiento { get; set; }

    public EstadoAtencion Estado { get; set; }

    public virtual ICollection<AtencionDiagnostico> AtencionDiagnostico { get; set; } = new List<AtencionDiagnostico>();

    public virtual CitaMedica Cita { get; set; } = null!;

    public virtual ICollection<RecetaDetalle> RecetaDetalle { get; set; } = new List<RecetaDetalle>();
}
