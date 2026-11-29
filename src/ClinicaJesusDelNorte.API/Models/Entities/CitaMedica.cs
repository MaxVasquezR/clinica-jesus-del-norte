using System;
using System.Collections.Generic;
using ClinicaJesusDelNorte.API.Models.Enums;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class CitaMedica : EntidadAuditable
{
    public string CodigoCita { get; set; } = null!;

    public int PacienteId { get; set; }

    public int MedicoId { get; set; }

    public int EspecialidadId { get; set; }

    public DateTime FechaHoraCita { get; set; }

    public string? MotivoConsulta { get; set; }

    public decimal PrecioConsulta { get; set; }

    public EstadoCita Estado { get; set; }

    public DateTime? FechaHoraLlegada { get; set; }

    public string? ObservacionCancelacion { get; set; }

    public virtual AtencionMedica? AtencionMedica { get; set; }

    public virtual Especialidad Especialidad { get; set; } = null!;

    public virtual ICollection<HistorialCita> HistorialCita { get; set; } = new List<HistorialCita>();

    public virtual Medico Medico { get; set; } = null!;

    public virtual Paciente Paciente { get; set; } = null!;

    public virtual ICollection<PagoTransaccion> PagoTransaccion { get; set; } = new List<PagoTransaccion>();

    public virtual Triaje? Triaje { get; set; }
}
