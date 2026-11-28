using System;
using System.Collections.Generic;

namespace ClinicaJesusDelNorte.API.Data.Scaffold;

public partial class PagoTransaccion
{
    public int Id { get; set; }

    public int CitaId { get; set; }

    public string CodigoTransaccion { get; set; } = null!;

    public decimal MontoTotal { get; set; }

    public string MetodoPago { get; set; } = null!;

    public string EstadoPago { get; set; } = null!;

    public string? NumeroOperacion { get; set; }

    public string TipoComprobante { get; set; } = null!;

    public string NumeroComprobante { get; set; } = null!;

    public string? RucCliente { get; set; }

    public string? RazonSocialCliente { get; set; }

    public string? MotivoAnulacion { get; set; }

    public DateTime FechaHoraPago { get; set; }

    public DateTime FechaCreacion { get; set; }

    public string UsuarioCreacion { get; set; } = null!;

    public DateTime? FechaActualizacion { get; set; }

    public string? UsuarioActualizacion { get; set; }

    public virtual CitaMedica Cita { get; set; } = null!;
}
