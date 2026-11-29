using System;
using System.Collections.Generic;
using ClinicaJesusDelNorte.API.Models.Enums;

namespace ClinicaJesusDelNorte.API.Models.Entities;

// Generado con Scaffold-DbContext desde SQL Server (plantilla CodeTemplates/EFCore/EntityType.t4).
// No editar: los agregados van en Models/Entities/Partials.
public partial class PagoTransaccion : EntidadAuditable
{
    public int CitaId { get; set; }

    public string CodigoTransaccion { get; set; } = null!;

    public decimal MontoTotal { get; set; }

    public MetodoPago MetodoPago { get; set; }

    public EstadoPago EstadoPago { get; set; }

    public string? NumeroOperacion { get; set; }

    public TipoComprobante TipoComprobante { get; set; }

    public string NumeroComprobante { get; set; } = null!;

    public string? RucCliente { get; set; }

    public string? RazonSocialCliente { get; set; }

    public string? MotivoAnulacion { get; set; }

    public DateTime FechaHoraPago { get; set; }

    public virtual CitaMedica Cita { get; set; } = null!;
}
