using System.Text.RegularExpressions;
using ClinicaJesusDelNorte.API.Models.Entities;
using ClinicaJesusDelNorte.API.Seguridad;
using Microsoft.EntityFrameworkCore;
using Microsoft.EntityFrameworkCore.Metadata.Builders;
using Microsoft.EntityFrameworkCore.Storage.ValueConversion;

namespace ClinicaJesusDelNorte.API.Data;

/// <summary>
/// Modelo de docs/citasync.jdl en SQL Server. Sigue las convenciones de JHipster:
/// tablas y columnas en snake_case, enums como texto en MAYÚSCULAS y BigDecimal como decimal(21,2).
/// Al guardar llena los cuatro campos de auditoría de toda entidad.
/// </summary>
public partial class ClinicaDbContext : DbContext
{
    private readonly IUsuarioActual _usuarioActual;

    public ClinicaDbContext(DbContextOptions<ClinicaDbContext> options, IUsuarioActual usuarioActual) : base(options)
    {
        _usuarioActual = usuarioActual;
    }

    public DbSet<Rol> Roles => Set<Rol>();
    public DbSet<Usuario> Usuarios => Set<Usuario>();
    public DbSet<Persona> Personas => Set<Persona>();
    public DbSet<Aseguradora> Aseguradoras => Set<Aseguradora>();
    public DbSet<Paciente> Pacientes => Set<Paciente>();
    public DbSet<Especialidad> Especialidades => Set<Especialidad>();
    public DbSet<Medico> Medicos => Set<Medico>();
    public DbSet<MedicoEspecialidad> MedicoEspecialidades => Set<MedicoEspecialidad>();
    public DbSet<HorarioMedico> Horarios => Set<HorarioMedico>();
    public DbSet<CitaMedica> Citas => Set<CitaMedica>();
    public DbSet<HistorialCita> HistorialCitas => Set<HistorialCita>();
    public DbSet<Triaje> Triajes => Set<Triaje>();
    public DbSet<AtencionMedica> Atenciones => Set<AtencionMedica>();
    public DbSet<Cie10> Cie10 => Set<Cie10>();
    public DbSet<AtencionDiagnostico> AtencionDiagnosticos => Set<AtencionDiagnostico>();
    public DbSet<RecetaDetalle> RecetaDetalles => Set<RecetaDetalle>();
    public DbSet<PagoTransaccion> Pagos => Set<PagoTransaccion>();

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
        var usuario = _usuarioActual.Username;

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

    protected override void OnModelCreating(ModelBuilder modelBuilder)
    {
        modelBuilder.Entity<Rol>(e =>
        {
            e.Property(r => r.Descripcion).HasMaxLength(200);
            e.HasIndex(r => r.Nombre).IsUnique();
        });

        modelBuilder.Entity<Usuario>(e =>
        {
            e.Property(u => u.Username).HasMaxLength(50);
            e.Property(u => u.ContrasenaHash).HasMaxLength(100);
            e.Property(u => u.RefreshTokenHash).HasMaxLength(100);
            e.HasIndex(u => u.Username).IsUnique();
            e.HasIndex(u => u.PersonaId).IsUnique();
            e.HasIndex(u => u.RefreshTokenHash);
            e.HasOne<Persona>().WithOne().HasForeignKey<Usuario>(u => u.PersonaId);
            e.HasOne<Rol>().WithMany().HasForeignKey(u => u.RolId);
            e.ToTable(t => t.HasCheckConstraint("ck_usuario_intentos_fallidos", "intentos_fallidos >= 0"));
        });

        modelBuilder.Entity<Persona>(e =>
        {
            e.Ignore(p => p.NombreCompleto);
            e.Property(p => p.NumeroDocumento).HasMaxLength(15);
            e.Property(p => p.Nombres).HasMaxLength(100);
            e.Property(p => p.Apellidos).HasMaxLength(100);
            e.Property(p => p.FechaNacimiento).HasColumnType("date");
            e.Property(p => p.Telefono).HasMaxLength(20);
            e.Property(p => p.Email).HasMaxLength(120);
            e.Property(p => p.Direccion).HasMaxLength(200);
            e.HasIndex(p => new { p.TipoDocumento, p.NumeroDocumento }).IsUnique();
        });

        modelBuilder.Entity<Aseguradora>(e =>
        {
            e.Property(a => a.Nombre).HasMaxLength(100);
            e.HasIndex(a => a.Nombre).IsUnique();
        });

        modelBuilder.Entity<Paciente>(e =>
        {
            e.Property(p => p.CodigoPaciente).HasMaxLength(13);
            e.Property(p => p.NumeroPoliza).HasMaxLength(40);
            e.Property(p => p.Alergias).HasMaxLength(500);
            e.HasIndex(p => p.CodigoPaciente).IsUnique();
            e.HasIndex(p => p.PersonaId).IsUnique();
            e.HasOne<Persona>().WithOne().HasForeignKey<Paciente>(p => p.PersonaId);
            e.HasOne<Aseguradora>().WithMany().HasForeignKey(p => p.AseguradoraId);
        });

        modelBuilder.Entity<Especialidad>(e =>
        {
            e.Property(x => x.Nombre).HasMaxLength(100);
            e.Property(x => x.Descripcion).HasMaxLength(300);
            e.HasIndex(x => x.Nombre).IsUnique();
            e.ToTable(t => t.HasCheckConstraint("ck_especialidad_precio_base", "precio_base >= 0"));
        });

        modelBuilder.Entity<Medico>(e =>
        {
            e.Property(m => m.CodigoColegiatura).HasMaxLength(20);
            e.Property(m => m.Rne).HasMaxLength(30);
            e.HasIndex(m => m.CodigoColegiatura).IsUnique();
            e.HasIndex(m => m.PersonaId).IsUnique();
            e.HasOne<Persona>().WithOne().HasForeignKey<Medico>(m => m.PersonaId);
        });

        modelBuilder.Entity<MedicoEspecialidad>(e =>
        {
            e.HasIndex(me => new { me.MedicoId, me.EspecialidadId }).IsUnique();
            e.HasOne<Medico>().WithMany().HasForeignKey(me => me.MedicoId);
            e.HasOne<Especialidad>().WithMany().HasForeignKey(me => me.EspecialidadId);
        });

        modelBuilder.Entity<HorarioMedico>(e =>
        {
            e.Property(h => h.HoraInicio).HasMaxLength(5);
            e.Property(h => h.HoraFin).HasMaxLength(5);
            e.Property(h => h.Consultorio).HasMaxLength(20);
            e.HasIndex(h => new { h.MedicoId, h.DiaSemana });
            e.HasOne<Medico>().WithMany().HasForeignKey(h => h.MedicoId);
            e.ToTable(t =>
            {
                t.HasCheckConstraint("ck_horario_medico_rango", "hora_inicio < hora_fin");
                t.HasCheckConstraint("ck_horario_medico_duracion", "duracion_cita_minutos BETWEEN 5 AND 240");
            });
        });

        modelBuilder.Entity<CitaMedica>(e =>
        {
            e.Property(c => c.CodigoCita).HasMaxLength(13);
            e.Property(c => c.MotivoConsulta).HasMaxLength(500);
            e.Property(c => c.ObservacionCancelacion).HasMaxLength(500);
            e.HasIndex(c => c.CodigoCita).IsUnique();
            e.HasIndex(c => new { c.MedicoId, c.FechaHoraCita });
            e.HasOne<Paciente>().WithMany().HasForeignKey(c => c.PacienteId);
            e.HasOne<Medico>().WithMany().HasForeignKey(c => c.MedicoId);
            e.HasOne<Especialidad>().WithMany().HasForeignKey(c => c.EspecialidadId);
            e.ToTable(t => t.HasCheckConstraint("ck_cita_medica_precio", "precio_consulta >= 0"));
        });

        modelBuilder.Entity<HistorialCita>(e =>
        {
            e.Property(h => h.Observacion).HasMaxLength(500);
            e.HasOne<CitaMedica>().WithMany().HasForeignKey(h => h.CitaId);
        });

        modelBuilder.Entity<Triaje>(e =>
        {
            e.Property(t => t.Sintomas).HasMaxLength(500);
            e.Property(t => t.PresionArterial).HasMaxLength(20);
            e.HasIndex(t => t.CitaId).IsUnique();
            e.HasOne<CitaMedica>().WithOne().HasForeignKey<Triaje>(t => t.CitaId);
        });

        modelBuilder.Entity<AtencionMedica>(e =>
        {
            e.Property(a => a.Evolucion).HasMaxLength(1000);
            e.Property(a => a.Tratamiento).HasMaxLength(1000);
            e.HasIndex(a => a.CitaId).IsUnique();
            e.HasOne<CitaMedica>().WithOne().HasForeignKey<AtencionMedica>(a => a.CitaId);
        });

        modelBuilder.Entity<Cie10>(e =>
        {
            e.Property(c => c.Codigo).HasMaxLength(8);
            e.Property(c => c.Descripcion).HasMaxLength(300);
            e.HasIndex(c => c.Codigo).IsUnique();
        });

        modelBuilder.Entity<AtencionDiagnostico>(e =>
        {
            e.Property(d => d.Observacion).HasMaxLength(500);
            e.HasIndex(d => new { d.AtencionId, d.Cie10Id }).IsUnique();
            e.HasOne<AtencionMedica>().WithMany().HasForeignKey(d => d.AtencionId);
            e.HasOne<Cie10>().WithMany().HasForeignKey(d => d.Cie10Id);
        });

        modelBuilder.Entity<RecetaDetalle>(e =>
        {
            e.Property(r => r.Medicamento).HasMaxLength(150);
            e.Property(r => r.Dosis).HasMaxLength(50);
            e.Property(r => r.Frecuencia).HasMaxLength(50);
            e.Property(r => r.Indicaciones).HasMaxLength(500);
            e.HasOne<AtencionMedica>().WithMany().HasForeignKey(r => r.AtencionId);
            e.ToTable(t => t.HasCheckConstraint("ck_receta_detalle_duracion", "duracion_dias BETWEEN 1 AND 365"));
        });

        modelBuilder.Entity<PagoTransaccion>(e =>
        {
            e.Property(p => p.CodigoTransaccion).HasMaxLength(19);
            e.Property(p => p.NumeroOperacion).HasMaxLength(40);
            e.Property(p => p.NumeroComprobante).HasMaxLength(13);
            e.Property(p => p.RucCliente).HasMaxLength(11);
            e.Property(p => p.RazonSocialCliente).HasMaxLength(150);
            e.Property(p => p.MotivoAnulacion).HasMaxLength(300);
            e.HasIndex(p => p.CodigoTransaccion).IsUnique();
            e.HasIndex(p => p.NumeroComprobante).IsUnique();
            e.HasOne<CitaMedica>().WithMany().HasForeignKey(p => p.CitaId);
            e.ToTable(t => t.HasCheckConstraint("ck_pago_transaccion_monto", "monto_total > 0"));
        });

        AplicarConvencionesJhipster(modelBuilder);
    }

    // Tablas y columnas en snake_case, auditoría obligatoria, enums en texto y sin borrado en cascada.
    private static void AplicarConvencionesJhipster(ModelBuilder modelBuilder)
    {
        foreach (var entidad in modelBuilder.Model.GetEntityTypes())
        {
            var builder = modelBuilder.Entity(entidad.ClrType);
            entidad.SetTableName(SnakeCase(entidad.ClrType.Name));

            foreach (var propiedad in entidad.GetProperties())
            {
                propiedad.SetColumnName(SnakeCase(propiedad.Name));

                var tipo = Nullable.GetUnderlyingType(propiedad.ClrType) ?? propiedad.ClrType;
                if (tipo.IsEnum)
                {
                    propiedad.SetValueConverter((ValueConverter)Activator.CreateInstance(
                        typeof(EnumMayusculasConverter<>).MakeGenericType(tipo))!);
                    propiedad.SetMaxLength(30);
                }
                else if (tipo == typeof(decimal))
                {
                    propiedad.SetPrecision(21);
                    propiedad.SetScale(2);
                }
                else if (tipo == typeof(string) && propiedad.GetMaxLength() is null)
                {
                    propiedad.SetMaxLength(50);
                }
            }

            if (typeof(EntidadAuditable).IsAssignableFrom(entidad.ClrType))
            {
                builder.Property(nameof(EntidadAuditable.UsuarioCreacion)).IsRequired().HasMaxLength(50);
                builder.Property(nameof(EntidadAuditable.UsuarioActualizacion)).HasMaxLength(50);
            }

            foreach (var fk in entidad.GetForeignKeys())
            {
                fk.DeleteBehavior = DeleteBehavior.Restrict;
            }
        }
    }

    private static string SnakeCase(string nombre) =>
        RegexSnake().Replace(nombre, "$1_$2").ToLowerInvariant();

    [GeneratedRegex("([a-z0-9])([A-Z])")]
    private static partial Regex RegexSnake();
}

/// <summary>
/// Guarda el enum como JHipster: EnTriaje se escribe EN_TRIAJE y se lee de vuelta.
/// </summary>
public class EnumMayusculasConverter<TEnum> : ValueConverter<TEnum, string> where TEnum : struct, Enum
{
    public EnumMayusculasConverter()
        : base(v => AMayusculas(v), v => DesdeMayusculas(v))
    {
    }

    private static string AMayusculas(TEnum valor) =>
        Regex.Replace(valor.ToString(), "([a-z0-9])([A-Z])", "$1_$2").ToUpperInvariant();

    private static TEnum DesdeMayusculas(string valor) =>
        Enum.Parse<TEnum>(valor.Replace("_", string.Empty), ignoreCase: true);
}
