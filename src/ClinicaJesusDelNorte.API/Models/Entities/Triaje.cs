using System;
using System.Collections.Generic;
using ClinicaJesusDelNorte.API.Models.Enums;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class Triaje : EntidadAuditable
{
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

    public PrioridadTriaje Prioridad { get; set; }

    public virtual CitaMedica Cita { get; set; } = null!;
}
