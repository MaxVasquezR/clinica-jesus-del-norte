using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Data.Scaffold;

public partial class Paciente
{
    public int Id { get; set; }

    public int PersonaId { get; set; }

    public string CodigoPaciente { get; set; } = null!;

    public int? AseguradoraId { get; set; }

    public string? NumeroPoliza { get; set; }

    public string? Alergias { get; set; }

    public bool Activo { get; set; }

    public DateTime FechaCreacion { get; set; }

    public string UsuarioCreacion { get; set; } = null!;

    public DateTime? FechaActualizacion { get; set; }

    public string? UsuarioActualizacion { get; set; }

    public virtual Aseguradora? Aseguradora { get; set; }

    public virtual ICollection<CitaMedica> CitaMedicas { get; set; } = new List<CitaMedica>();

    public virtual Persona Persona { get; set; } = null!;
}
