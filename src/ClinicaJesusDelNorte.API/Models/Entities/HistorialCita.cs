using System;
using System.Collections.Generic;
using ClinicaJesusDelNorte.API.Models.Enums;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class HistorialCita : EntidadAuditable
{
    public int CitaId { get; set; }

    public EstadoCita? EstadoAnterior { get; set; }

    public EstadoCita EstadoNuevo { get; set; }

    public string? Observacion { get; set; }

    public virtual CitaMedica Cita { get; set; } = null!;
}
