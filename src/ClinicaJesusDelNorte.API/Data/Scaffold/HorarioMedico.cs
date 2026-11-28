using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Data.Scaffold;

public partial class HorarioMedico
{
    public int Id { get; set; }

    public int MedicoId { get; set; }

    public string DiaSemana { get; set; } = null!;

    public string HoraInicio { get; set; } = null!;

    public string HoraFin { get; set; } = null!;

    public int DuracionCitaMinutos { get; set; }

    public string? Consultorio { get; set; }

    public bool Activo { get; set; }

    public DateTime FechaCreacion { get; set; }

    public string UsuarioCreacion { get; set; } = null!;

    public DateTime? FechaActualizacion { get; set; }

    public string? UsuarioActualizacion { get; set; }

    public virtual Medico Medico { get; set; } = null!;
}
