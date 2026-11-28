using ClinicaJesusDelNorte.API.Seguridad;
using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Design;

namespace ClinicaJesusDelNorte.API.Data;

/// <summary>
/// Crea el DbContext para dotnet ef (migraciones y script) con la misma cadena de conexión de la API.
/// </summary>
public class ClinicaDbContextFactory : IDesignTimeDbContextFactory<ClinicaDbContext>
{
    public ClinicaDbContext CreateDbContext(string[] args)
    {
        var configuracion = new ConfigurationBuilder()
            .SetBasePath(Directory.GetCurrentDirectory())
            .AddJsonFile("appsettings.json", optional: true)
            .AddEnvironmentVariables()
            .Build();

        var options = new DbContextOptionsBuilder<ClinicaDbContext>()
            .UseSqlServer(configuracion.GetConnectionString("Clinica"))
            .Options;
        return new ClinicaDbContext(options, new UsuarioActual(new HttpContextAccessor()));
    }
}
