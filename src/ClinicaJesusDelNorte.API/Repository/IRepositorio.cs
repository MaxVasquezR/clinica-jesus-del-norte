using System.Linq.Expressions;
using ClinicaJesusDelNorte.API.Models.Entities;

namespace ClinicaJesusDelNorte.API.Repository;

/// <summary>
/// Acceso a una tabla de SQL Server con Entity Framework Core.
/// Los filtros son expresiones LINQ que EF traduce a SQL.
/// </summary>
public interface IRepositorio<T> where T : EntidadAuditable
{
    /// <summary>Consulta sin ejecutar, para paginar o combinar en SQL.</summary>
    IQueryable<T> Query();
    IReadOnlyList<T> GetAll();
    T? GetById(int id);
    IReadOnlyList<T> Find(Expression<Func<T, bool>> filtro);
    T? FirstOrDefault(Expression<Func<T, bool>> filtro);
    bool Any(Expression<Func<T, bool>> filtro);
    T Add(T entidad);
    T Update(T entidad);
}
