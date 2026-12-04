using System.Net;
using System.Net.Http.Headers;
using System.Net.Http.Json;
using System.Text.Json;
using System.Text.Json.Serialization;
using ClinicaJesusDelNorte.Web.Models.Common;
using ClinicaJesusDelNorte.Web.Models.DTOs;
using Microsoft.AspNetCore.Components;

namespace ClinicaJesusDelNorte.Web.Components.Services;

public class ApiException : Exception
{
    public ApiException(int status, string message) : base(message)
    {
        Status = status;
    }

    public int Status { get; }
}

/// <summary>
/// Llama a la API del backend JHipster con el token de la sesión y renueva el token cuando vence.
/// </summary>
public class ApiCliente
{
    /// <summary>HttpClient con la dirección de JHipster (JHipster:Url en appsettings.json).</summary>
    public const string NombreCliente = "JHipster";

    private readonly IHttpClientFactory _clientes;
    private readonly NavigationManager _navegacion;
    private readonly SesionClinica _sesion;
    private readonly JsonSerializerOptions _json = new(JsonSerializerDefaults.Web)
    {
        Converters = { new JsonStringEnumConverter() }
    };

    public ApiCliente(IHttpClientFactory clientes, NavigationManager navegacion, SesionClinica sesion)
    {
        _clientes = clientes;
        _navegacion = navegacion;
        _sesion = sesion;
    }

    public Task<T> GetAsync<T>(string ruta) => EnviarAsync<T>(HttpMethod.Get, ruta);

    public Task<T> PostAsync<T>(string ruta, object cuerpo) => EnviarAsync<T>(HttpMethod.Post, ruta, cuerpo);

    public Task<T> PutAsync<T>(string ruta, object cuerpo) => EnviarAsync<T>(HttpMethod.Put, ruta, cuerpo);

    public Task<T> PatchAsync<T>(string ruta, object? cuerpo = null) => EnviarAsync<T>(HttpMethod.Patch, ruta, cuerpo);

    public Task<T> DeleteAsync<T>(string ruta, object? cuerpo = null) => EnviarAsync<T>(HttpMethod.Delete, ruta, cuerpo);

    /// <summary>Devuelve null si el registro no existe (404) o si el rol no puede verlo (403).</summary>
    public async Task<T?> LeerOpcionalAsync<T>(string ruta) where T : class
    {
        try
        {
            return await GetAsync<T>(ruta);
        }
        catch (ApiException ex) when (ex.Status is StatusCodes.Status404NotFound or StatusCodes.Status403Forbidden)
        {
            return null;
        }
    }

    private async Task<T> EnviarAsync<T>(HttpMethod metodo, string ruta, object? cuerpo = null, bool reintento = false)
    {
        var cliente = _clientes.CreateClient(NombreCliente);
        using var solicitud = new HttpRequestMessage(metodo, ruta);
        if (cuerpo is not null)
        {
            solicitud.Content = JsonContent.Create(cuerpo, options: _json);
        }

        if (!string.IsNullOrEmpty(_sesion.Actual?.Token))
        {
            solicitud.Headers.Authorization = new AuthenticationHeaderValue("Bearer", _sesion.Actual.Token);
        }

        HttpResponseMessage respuesta;
        try
        {
            respuesta = await cliente.SendAsync(solicitud);
        }
        // Conexión rechazada, o sin respuesta dentro del tiempo límite del cliente (Program.cs).
        catch (Exception ex) when (ex is HttpRequestException or TaskCanceledException)
        {
            throw new ApiException(StatusCodes.Status503ServiceUnavailable,
                $"No se pudo conectar con el backend JHipster ({cliente.BaseAddress}). Verifique que esté encendido.");
        }
        var texto = await respuesta.Content.ReadAsStringAsync();
        var json = string.IsNullOrWhiteSpace(texto)
            ? null
            : JsonSerializer.Deserialize<ApiResponse<T>>(texto, _json);

        if (respuesta.StatusCode == HttpStatusCode.Unauthorized
            && ruta is not "api/auth/login" and not "api/auth/refresh"
            && !reintento)
        {
            if (await RenovarAsync())
            {
                return await EnviarAsync<T>(metodo, ruta, cuerpo, true);
            }

            await _sesion.CerrarAsync();
            _navegacion.NavigateTo("/", forceLoad: true);
            throw new ApiException(StatusCodes.Status401Unauthorized, "Debe iniciar sesión.");
        }

        if (!respuesta.IsSuccessStatusCode || json?.Success == false)
        {
            var mensaje = json?.Message ?? "No se pudo completar la operación.";
            if (json?.Errors?.Any() == true)
            {
                mensaje += " " + string.Join(" ", json.Errors);
            }

            throw new ApiException((int)respuesta.StatusCode, mensaje);
        }

        return json!.Data!;
    }

    private async Task<bool> RenovarAsync()
    {
        if (string.IsNullOrEmpty(_sesion.Actual?.RefreshToken))
        {
            return false;
        }

        try
        {
            var nuevo = await EnviarAsync<LoginResponseDto>(
                HttpMethod.Post,
                "api/auth/refresh",
                new RefreshDto { RefreshToken = _sesion.Actual.RefreshToken },
                reintento: true);
            await _sesion.GuardarAsync(nuevo);
            return true;
        }
        catch (ApiException)
        {
            return false;
        }
    }
}
