using ClinicaJesusDelNorte.API.Models.Entities;
using ClinicaJesusDelNorte.API.Seguridad;
using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Storage.ValueConversion;

namespace ClinicaJesusDelNorte.API.Data;

/// <summary>
/// Agregados a <see cref="ClinicaDbContext"/>, que genera Scaffold-DbContext desde la base.
/// Van en este archivo para que un nuevo scaffold no los borre: la auditoría con el
/// usuario del token y la conversión de enums (EnTriaje en C#, 'EN_TRIAJE' en la base).
/// </summary>
public partial class ClinicaDbContext
{
    private readonly IUsuarioActual? _usuarioActual;

    public ClinicaDbContext(DbContextOptions<ClinicaDbContext> options, IUsuarioActual usuarioActual)
        : this(options)
    {
        _usuarioActual = usuarioActual;
    }

    public override int SaveChanges(bool acceptAllChangesOnSuccess)
    {
        LlenarAuditoria();
        return base.SaveChanges(acceptAllChangesOnSuccess);
    }

    public override Task<int> SaveChangesAsync(bool acceptAllChangesOnSuccess, CancellationToken cancellationToken = default)
    {
        LlenarAuditoria();
        return base.SaveChangesAsync(acceptAllChangesOnSuccess, cancellationToken);
    }

    // Único lugar que asigna la auditoría: el usuario del token, o SISTEMA sin sesión.
    private void LlenarAuditoria()
    {
        var ahora = DateTime.UtcNow;
        var usuario = _usuarioActual?.Username ?? UsuarioActual.Sistema;

        foreach (var entrada in ChangeTracker.Entries<EntidadAuditable>())
        {
            if (entrada.State == EntityState.Added)
            {
                entrada.Entity.FechaCreacion = ahora;
                entrada.Entity.UsuarioCreacion = usuario;
                entrada.Entity.FechaActualizacion = null;
                entrada.Entity.UsuarioActualizacion = null;
            }
            else if (entrada.State == EntityState.Modified)
            {
                entrada.Property(e => e.FechaCreacion).IsModified = false;
                entrada.Property(e => e.UsuarioCreacion).IsModified = false;
                entrada.Entity.FechaActualizacion = ahora;
                entrada.Entity.UsuarioActualizacion = usuario;
            }
        }
    }

    // Las columnas de estado y tipo son texto en la base; en C# son enums (ver CodeTemplates/EFCore/EntityType.t4).
    partial void OnModelCreatingPartial(ModelBuilder modelBuilder)
    {
        foreach (var propiedad in modelBuilder.Model.GetEntityTypes().SelectMany(e => e.GetProperties()))
        {
            var tipo = Nullable.GetUnderlyingType(propiedad.ClrType) ?? propiedad.ClrType;
            if (tipo.IsEnum)
            {
                propiedad.SetValueConverter((ValueConverter)Activator.CreateInstance(
                    typeof(EnumMayusculasConverter<>).MakeGenericType(tipo))!);
            }
        }
    }
}
