using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Data.Scaffold;

public partial class CitaMedica
{
    public int Id { get; set; }

    public string CodigoCita { get; set; } = null!;

    public int PacienteId { get; set; }

    public int MedicoId { get; set; }

    public int EspecialidadId { get; set; }

    public DateTime FechaHoraCita { get; set; }

    public string? MotivoConsulta { get; set; }

    public decimal PrecioConsulta { get; set; }

    public string Estado { get; set; } = null!;

    public DateTime? FechaHoraLlegada { get; set; }

    public string? ObservacionCancelacion { get; set; }

    public DateTime FechaCreacion { get; set; }

    public string UsuarioCreacion { get; set; } = null!;

    public DateTime? FechaActualizacion { get; set; }

    public string? UsuarioActualizacion { get; set; }

    public virtual AtencionMedica? AtencionMedica { get; set; }

    public virtual Especialidad Especialidad { get; set; } = null!;

    public virtual ICollection<HistorialCitum> HistorialCita { get; set; } = new List<HistorialCitum>();

    public virtual Medico Medico { get; set; } = null!;

    public virtual Paciente Paciente { get; set; } = null!;

    public virtual ICollection<PagoTransaccion> PagoTransaccions { get; set; } = new List<PagoTransaccion>();

    public virtual Triaje? Triaje { get; set; }
}
