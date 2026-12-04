using ClinicaJesusDelNorte.Web.Models.DTOs;
using ClinicaJesusDelNorte.Web.Models.Enums;
using Microsoft.AspNetCore.Components.Server.ProtectedBrowserStorage;

namespace ClinicaJesusDelNorte.Web.Components.Services;

/// <summary>
/// Sesión del personal en el navegador (cifrada). El rol solo decide qué botones se muestran:
/// la API vuelve a validar el rol en cada llamada.
/// </summary>
public class SesionClinica
{
    private readonly ProtectedLocalStorage _almacen;

    public SesionClinica(ProtectedLocalStorage almacen)
    {
        _almacen = almacen;
    }

    public LoginResponseDto? Actual { get; private set; }

    public TipoRol? Rol => Actual?.Usuario.Rol;

    public string Nombre => Actual?.Usuario.Persona.NombreCompleto is { Length: > 0 } nombre
        ? nombre
        : Actual?.Usuario.Username ?? string.Empty;

    public bool Es(params TipoRol[] roles) => Rol is { } rol && roles.Contains(rol);

    public async Task CargarAsync()
    {
        try
        {
            var guardado = await _almacen.GetAsync<LoginResponseDto>("sesion");
            Actual = guardado.Success ? guardado.Value : null;
        }
        catch (System.Security.Cryptography.CryptographicException)
        {
            // Sesión guardada con otra clave o con el formato anterior: se pide iniciar sesión de nuevo.
            await CerrarAsync();
        }
    }

    public async Task GuardarAsync(LoginResponseDto data)
    {
        Actual = data;
        await _almacen.SetAsync("sesion", data);
    }

    public async Task CerrarAsync()
    {
        Actual = null;
        await _almacen.DeleteAsync("sesion");
    }

    public static string NombreRol(TipoRol? rol) => rol switch
    {
        TipoRol.Administrador => "Administración",
        TipoRol.Recepcionista => "Recepción",
        TipoRol.Enfermera => "Enfermería",
        TipoRol.Medico => "Médico",
        TipoRol.Cajero => "Caja",
        _ => string.Empty
    };
}
