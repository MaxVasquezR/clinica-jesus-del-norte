using ClinicaJesusDelNorte.Web.Models.Enums;

namespace ClinicaJesusDelNorte.Web.Models.DTOs;

public class CrearTriajeDto
{
    public string? Sintomas { get; set; }
    public string? PresionArterial { get; set; }
    public int? FrecuenciaCardiaca { get; set; }
    public int? FrecuenciaRespiratoria { get; set; }
    public int? SaturacionOxigeno { get; set; }
    public decimal? Temperatura { get; set; }
    public decimal? PesoKg { get; set; }
    public decimal? TallaCm { get; set; }
    public PrioridadTriaje Prioridad { get; set; } = PrioridadTriaje.Media;
}

public class TriajeResponseDto : AuditoriaResponseDto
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
    public PrioridadTriaje Prioridad { get; set; }
}

public class IniciarAtencionDto
{
    public string? Evolucion { get; set; }
    public string? Tratamiento { get; set; }
}

public class ActualizarAtencionDto
{
    public string? Evolucion { get; set; }
    public string? Tratamiento { get; set; }
    public EstadoAtencion Estado { get; set; } = EstadoAtencion.EnCurso;
}

public class AtencionResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public int CitaId { get; set; }
    public DateTime FechaHoraInicio { get; set; }
    public DateTime? FechaHoraFin { get; set; }
    public string? Evolucion { get; set; }
    public string? Tratamiento { get; set; }
    public EstadoAtencion Estado { get; set; }
    public List<AtencionDiagnosticoResponseDto> Diagnosticos { get; set; } = [];
    public List<RecetaDetalleResponseDto> Receta { get; set; } = [];
}

public class CrearDiagnosticoDto
{
    public int Cie10Id { get; set; }
    public bool Principal { get; set; }
    public string? Observacion { get; set; }
}

public class AtencionDiagnosticoResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public int AtencionId { get; set; }
    public int Cie10Id { get; set; }
    public string Codigo { get; set; } = string.Empty;
    public string Descripcion { get; set; } = string.Empty;
    public bool Principal { get; set; }
    public string? Observacion { get; set; }
}

public class CrearRecetaDetalleDto
{
    public string Medicamento { get; set; } = string.Empty;
    public string Dosis { get; set; } = string.Empty;
    public string Frecuencia { get; set; } = string.Empty;
    public int DuracionDias { get; set; }
    public string? Indicaciones { get; set; }
}

public class RecetaDetalleResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public int AtencionId { get; set; }
    public string Medicamento { get; set; } = string.Empty;
    public string Dosis { get; set; } = string.Empty;
    public string Frecuencia { get; set; } = string.Empty;
    public int DuracionDias { get; set; }
    public string? Indicaciones { get; set; }
}

public class CrearPagoDto
{
    public decimal MontoTotal { get; set; }
    public MetodoPago MetodoPago { get; set; }
    public string? NumeroOperacion { get; set; }
    public TipoComprobante TipoComprobante { get; set; } = TipoComprobante.Boleta;
    public string? RucCliente { get; set; }
    public string? RazonSocialCliente { get; set; }
}

/// <summary>
/// Anula o reembolsa un pago. Ambos exigen motivo.
/// </summary>
public class CambiarEstadoPagoDto
{
    public EstadoPago Estado { get; set; }
    public string Motivo { get; set; } = string.Empty;
}

public class PagoResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public int CitaId { get; set; }
    public string CodigoTransaccion { get; set; } = string.Empty;
    public decimal MontoTotal { get; set; }
    public MetodoPago MetodoPago { get; set; }
    public EstadoPago EstadoPago { get; set; }
    public string? NumeroOperacion { get; set; }
    public TipoComprobante TipoComprobante { get; set; }
    public string NumeroComprobante { get; set; } = string.Empty;
    public string? RucCliente { get; set; }
    public string? RazonSocialCliente { get; set; }
    public string? MotivoAnulacion { get; set; }
    public DateTime FechaHoraPago { get; set; }
}
