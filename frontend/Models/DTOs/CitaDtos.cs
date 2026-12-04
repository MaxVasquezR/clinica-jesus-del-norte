using ClinicaJesusDelNorte.Web.Models.Enums;

namespace ClinicaJesusDelNorte.Web.Models.DTOs;

public class CrearCitaDto
{
    public int PacienteId { get; set; }
    public int MedicoId { get; set; }
    public int EspecialidadId { get; set; }
    public DateTime? FechaHoraCita { get; set; }
    public string? MotivoConsulta { get; set; }
}

public class CambiarEstadoCitaDto
{
    public EstadoCita Estado { get; set; }
    public string? Observacion { get; set; }
}

public class CancelarCitaDto
{
    public string ObservacionCancelacion { get; set; } = string.Empty;
}

public class CitaResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public string CodigoCita { get; set; } = string.Empty;
    public int PacienteId { get; set; }
    public string? PacienteNombre { get; set; }
    public int MedicoId { get; set; }
    public string? MedicoNombre { get; set; }
    public int EspecialidadId { get; set; }
    public string? EspecialidadNombre { get; set; }
    public DateTime FechaHoraCita { get; set; }
    public string? MotivoConsulta { get; set; }
    public decimal PrecioConsulta { get; set; }
    public EstadoCita Estado { get; set; }
    public DateTime? FechaHoraLlegada { get; set; }
    public string? ObservacionCancelacion { get; set; }
}

public class HistorialCitaResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public int CitaId { get; set; }
    public EstadoCita? EstadoAnterior { get; set; }
    public EstadoCita EstadoNuevo { get; set; }
    public string? Observacion { get; set; }
}
