using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Data.Scaffold;

public partial class Triaje
{
    public int Id { get; set; }

    public int CitaId { get; set; }

    public DateTime FechaHoraTriaje { get; set; }

    public string? Sintomas { get; set; }

    public string? PresionArterial { get; set; }

    public int? FrecuenciaCardiaca { get; set; }

    public int? FrecuenciaRespiratoria { get; set; }

    public int? SaturacionOxigeno { get; set; }

    public decimal? Temperatura { get; set; }

    public decimal? PesoKg { get; set; }

    public decimal? TallaCm { get; set; }

    public string Prioridad { get; set; } = null!;

    public DateTime FechaCreacion { get; set; }

    public string UsuarioCreacion { get; set; } = null!;

    public DateTime? FechaActualizacion { get; set; }

    public string? UsuarioActualizacion { get; set; }

    public virtual CitaMedica Cita { get; set; } = null!;
}
