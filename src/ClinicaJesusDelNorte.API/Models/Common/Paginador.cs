namespace ClinicaJesusDelNorte.API.Models.Common;

/// <summary>
/// Pagina con los mismos límites en todos los servicios: en SQL Server (IQueryable) o en memoria.
/// </summary>
public static class Paginador
{
    private const int TamanioMaximo = 100;

    /// <summary>Cuenta y pagina en la base (COUNT + OFFSET/FETCH); solo trae la página pedida.</summary>
    public static PagedResult<TDestino> Crear<TOrigen, TDestino>(
        IQueryable<TOrigen> origen,
        int page,
        int size,
        Func<TOrigen, TDestino> map)
    {
        page = Math.Max(page, 0);
        size = Math.Clamp(size, 1, TamanioMaximo);
        var omitir = (int)Math.Min((long)page * size, int.MaxValue);
        var total = origen.Count();

        return new PagedResult<TDestino>
        {
            Items = origen.Skip(omitir).Take(size).ToList().Select(map).ToList(),
            Page = page,
            Size = size,
            TotalItems = total,
            TotalPages = (int)Math.Ceiling(total / (double)size)
        };
    }

    public static PagedResult<TDestino> Crear<TOrigen, TDestino>(
        IReadOnlyCollection<TOrigen> origen,
        int page,
        int size,
        Func<TOrigen, TDestino> map)
    {
        page = Math.Max(page, 0);
        size = Math.Clamp(size, 1, TamanioMaximo);
        var omitir = (int)Math.Min((long)page * size, int.MaxValue);

        return new PagedResult<TDestino>
        {
            Items = origen.Skip(omitir).Take(size).Select(map).ToList(),
            Page = page,
            Size = size,
            TotalItems = origen.Count,
            TotalPages = (int)Math.Ceiling(origen.Count / (double)size)
        };
    }
}
