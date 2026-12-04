using ClinicaJesusDelNorte.Web.Models.Enums;

namespace ClinicaJesusDelNorte.Web.Models.DTOs;

public class CrearMedicoDto
{
    public DatosPersonaDto Persona { get; set; } = new();
    public string CodigoColegiatura { get; set; } = string.Empty;
    public string? Rne { get; set; }
    public List<int> EspecialidadIds { get; set; } = [];
    public bool Activo { get; set; } = true;
}

public class MedicoResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public string CodigoColegiatura { get; set; } = string.Empty;
    public string? Rne { get; set; }
    public bool Activo { get; set; }
    public PersonaResponseDto Persona { get; set; } = new();
    public List<MedicoEspecialidadResponseDto> Especialidades { get; set; } = [];
}

public class MedicoEspecialidadResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public int EspecialidadId { get; set; }
    public string EspecialidadNombre { get; set; } = string.Empty;
    public bool Activo { get; set; }
}

public class HorarioMedicoDto
{
    public DiaSemana DiaSemana { get; set; }
    public string HoraInicio { get; set; } = string.Empty;
    public string HoraFin { get; set; } = string.Empty;
    public int DuracionCitaMinutos { get; set; } = 30;
    public string? Consultorio { get; set; }
    public bool Activo { get; set; } = true;
}

public class HorarioMedicoResponseDto : AuditoriaResponseDto
{
    public int Id { get; set; }
    public int MedicoId { get; set; }
    public DiaSemana DiaSemana { get; set; }
    public string HoraInicio { get; set; } = string.Empty;
    public string HoraFin { get; set; } = string.Empty;
    public int DuracionCitaMinutos { get; set; }
    public string? Consultorio { get; set; }
    public bool Activo { get; set; }
}
