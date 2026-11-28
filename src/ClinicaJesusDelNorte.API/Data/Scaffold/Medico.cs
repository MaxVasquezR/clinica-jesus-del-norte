using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Data.Scaffold;

public partial class Medico
{
    public int Id { get; set; }

    public int PersonaId { get; set; }

    public string CodigoColegiatura { get; set; } = null!;

    public string? Rne { get; set; }

    public bool Activo { get; set; }

    public DateTime FechaCreacion { get; set; }

    public string UsuarioCreacion { get; set; } = null!;

    public DateTime? FechaActualizacion { get; set; }

    public string? UsuarioActualizacion { get; set; }

    public virtual ICollection<CitaMedica> CitaMedicas { get; set; } = new List<CitaMedica>();

    public virtual ICollection<HorarioMedico> HorarioMedicos { get; set; } = new List<HorarioMedico>();

    public virtual ICollection<MedicoEspecialidad> MedicoEspecialidads { get; set; } = new List<MedicoEspecialidad>();

    public virtual Persona Persona { get; set; } = null!;
}
