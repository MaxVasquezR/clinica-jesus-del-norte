using System.Linq.Expressions;
using ClinicaJesusDelNorte.API.Data;
using ClinicaJesusDelNorte.API.Models.Entities;
using Microsoft.EntityFrameworkCore;

namespace ClinicaJesusDelNorte.API.Repository;

/// <summary>
/// Repositorio genérico sobre <see cref="ClinicaDbContext"/>. Add y Update guardan al instante;
/// la auditoría la llena el DbContext al guardar, así ninguna tabla queda sin ella.
/// </summary>
public class Repositorio<T> : IRepositorio<T> where T : EntidadAuditable
{
    private readonly ClinicaDbContext _db;
    private readonly DbSet<T> _set;

    public Repositorio(ClinicaDbContext db)
    {
        _db = db;
        _set = db.Set<T>();
    }

    public IQueryable<T> Query() => _set;

    public IReadOnlyList<T> GetAll() => _set.OrderBy(e => e.Id).ToList();

    public T? GetById(int id) => _set.Find(id);

    public IReadOnlyList<T> Find(Expression<Func<T, bool>> filtro) =>
        _set.Where(filtro).OrderBy(e => e.Id).ToList();

    public T? FirstOrDefault(Expression<Func<T, bool>> filtro) => _set.FirstOrDefault(filtro);

    public bool Any(Expression<Func<T, bool>> filtro) => _set.Any(filtro);

    public T Add(T entidad)
    {
        _set.Add(entidad);
        _db.SaveChanges();
        return entidad;
    }

    public T Update(T entidad)
    {
        if (_db.Entry(entidad).State == EntityState.Detached)
        {
            _set.Update(entidad);
        }

        _db.SaveChanges();
        return entidad;
    }
}
