using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Data.Scaffold;

public partial class MedicoEspecialidad
{
    public int Id { get; set; }

    public int MedicoId { get; set; }

    public int EspecialidadId { get; set; }

    public bool Activo { get; set; }

    public DateTime FechaCreacion { get; set; }

    public string UsuarioCreacion { get; set; } = null!;

    public DateTime? FechaActualizacion { get; set; }

    public string? UsuarioActualizacion { get; set; }

    public virtual Especialidad Especialidad { get; set; } = null!;

    public virtual Medico Medico { get; set; } = null!;
}
