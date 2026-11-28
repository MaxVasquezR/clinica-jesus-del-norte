using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Data.Scaffold;

public partial class AtencionMedica
{
    public int Id { get; set; }

    public int CitaId { get; set; }

    public DateTime FechaHoraInicio { get; set; }

    public DateTime? FechaHoraFin { get; set; }

    public string? Evolucion { get; set; }

    public string? Tratamiento { get; set; }

    public string Estado { get; set; } = null!;

    public DateTime FechaCreacion { get; set; }

    public string UsuarioCreacion { get; set; } = null!;

    public DateTime? FechaActualizacion { get; set; }

    public string? UsuarioActualizacion { get; set; }

    public virtual ICollection<AtencionDiagnostico> AtencionDiagnosticos { get; set; } = new List<AtencionDiagnostico>();

    public virtual CitaMedica Cita { get; set; } = null!;

    public virtual ICollection<RecetaDetalle> RecetaDetalles { get; set; } = new List<RecetaDetalle>();
}
