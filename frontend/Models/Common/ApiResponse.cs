namespace ClinicaJesusDelNorte.Web.Models.Common;

/// <summary>
/// Envoltorio estándar de respuestas de la API CitaSync.
/// </summary>
public class ApiResponse<T>
{
    public bool Success { get; set; }
    public string Message { get; set; } = string.Empty;
    public T? Data { get; set; }
    public IEnumerable<string>? Errors { get; set; }
}

/// <summary>
/// Respuesta paginada reutilizable.
/// </summary>
public class PagedResult<T>
{
    public IEnumerable<T> Items { get; set; } = [];
    public int Page { get; set; }
    public int Size { get; set; }
    public int TotalItems { get; set; }
    public int TotalPages { get; set; }
}
