using ClinicaJesusDelNorte.API.Models.Common;
using Microsoft.AspNetCore.Mvc;
using Microsoft.AspNetCore.Mvc.Filters;

namespace ClinicaJesusDelNorte.API.Seguridad;

/// <summary>
/// Filtro de autorización por rol. Responde 401 sin sesión y 403 si el rol no alcanza,
/// con un mensaje que dice qué roles pueden hacer la operación.
/// Acepta roles sueltos o listas separadas por coma (<see cref="Roles.Clinico"/>).
/// </summary>
[AttributeUsage(AttributeTargets.Class | AttributeTargets.Method, AllowMultiple = true)]
public class FiltroRolAttribute : Attribute, IAuthorizationFilter
{
    private readonly string[] _roles;

    public FiltroRolAttribute(params string[] roles)
    {
        _roles = roles
            .SelectMany(r => r.Split(',', StringSplitOptions.RemoveEmptyEntries | StringSplitOptions.TrimEntries))
            .ToArray();
    }

    public void OnAuthorization(AuthorizationFilterContext context)
    {
        var usuario = context.HttpContext.User;
        if (usuario.Identity?.IsAuthenticated != true)
        {
            context.Result = new UnauthorizedObjectResult(
                ApiResponse<object>.Fail("Debe iniciar sesión: envíe el token en la cabecera Authorization: Bearer {token}."));
            return;
        }

        if (_roles.Length > 0 && !_roles.Any(usuario.IsInRole))
        {
            context.Result = new ObjectResult(
                ApiResponse<object>.Fail($"Su rol no tiene permiso para esta operación. Roles permitidos: {string.Join(", ", _roles)}."))
            {
                StatusCode = StatusCodes.Status403Forbidden
            };
        }
    }
}
