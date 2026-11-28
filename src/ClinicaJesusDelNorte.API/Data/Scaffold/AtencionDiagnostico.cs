using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Data.Scaffold;

public partial class AtencionDiagnostico
{
    public int Id { get; set; }

    public int AtencionId { get; set; }

    public int Cie10Id { get; set; }

    public bool Principal { get; set; }

    public string? Observacion { get; set; }

    public DateTime FechaCreacion { get; set; }

    public string UsuarioCreacion { get; set; } = null!;

    public DateTime? FechaActualizacion { get; set; }

    public string? UsuarioActualizacion { get; set; }

    public virtual AtencionMedica Atencion { get; set; } = null!;

    public virtual Cie10 Cie10 { get; set; } = null!;
}
