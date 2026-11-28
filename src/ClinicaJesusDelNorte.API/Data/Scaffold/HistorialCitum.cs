using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Data.Scaffold;

public partial class HistorialCitum
{
    public int Id { get; set; }

    public int CitaId { get; set; }

    public string? EstadoAnterior { get; set; }

    public string EstadoNuevo { get; set; } = null!;

    public string? Observacion { get; set; }

    public DateTime FechaCreacion { get; set; }

    public string UsuarioCreacion { get; set; } = null!;

    public DateTime? FechaActualizacion { get; set; }

    public string? UsuarioActualizacion { get; set; }

    public virtual CitaMedica Cita { get; set; } = null!;
}
