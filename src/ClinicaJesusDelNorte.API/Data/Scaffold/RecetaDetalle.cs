using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Data.Scaffold;

public partial class RecetaDetalle
{
    public int Id { get; set; }

    public int AtencionId { get; set; }

    public string Medicamento { get; set; } = null!;

    public string Dosis { get; set; } = null!;

    public string Frecuencia { get; set; } = null!;

    public int DuracionDias { get; set; }

    public string? Indicaciones { get; set; }

    public DateTime FechaCreacion { get; set; }

    public string UsuarioCreacion { get; set; } = null!;

    public DateTime? FechaActualizacion { get; set; }

    public string? UsuarioActualizacion { get; set; }

    public virtual AtencionMedica Atencion { get; set; } = null!;
}
