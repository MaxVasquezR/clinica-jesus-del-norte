namespace ClinicaJesusDelNorte.API.Models.Entities;

/// <summary>
/// Agregado a la entidad Persona generada por Scaffold-DbContext. No se guarda en la base.
/// </summary>
public partial class Persona
{
    public string NombreCompleto => $"{Nombres} {Apellidos}".Trim();
}
