using System;
using System.Collections.Generic;
using ClinicaJesusDelNorte.API.Models.Enums;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class HorarioMedico : EntidadAuditable
{
    public int MedicoId { get; set; }

    public DiaSemana DiaSemana { get; set; }

    public string HoraInicio { get; set; } = null!;

    public string HoraFin { get; set; } = null!;

    public int DuracionCitaMinutos { get; set; }

    public string? Consultorio { get; set; }

    public bool Activo { get; set; }

    public virtual Medico Medico { get; set; } = null!;
}
