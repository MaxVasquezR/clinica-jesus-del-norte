using System;
using System.Collections.Generic;
using Microsoft.EntityFrameworkCore;

namespace ClinicaJesusDelNorte.API.Data.Scaffold;

public partial class ClinicaScaffoldContext : DbContext
{
    public ClinicaScaffoldContext(DbContextOptions<ClinicaScaffoldContext> options)
        : base(options)
    {
    }

    public virtual DbSet<Aseguradora> Aseguradoras { get; set; }

    public virtual DbSet<AtencionDiagnostico> AtencionDiagnosticos { get; set; }

    public virtual DbSet<AtencionMedica> AtencionMedicas { get; set; }

    public virtual DbSet<Cie10> Cie10s { get; set; }

    public virtual DbSet<CitaMedica> CitaMedicas { get; set; }

    public virtual DbSet<Especialidad> Especialidads { get; set; }

    public virtual DbSet<HistorialCitum> HistorialCita { get; set; }

    public virtual DbSet<HorarioMedico> HorarioMedicos { get; set; }

    public virtual DbSet<Medico> Medicos { get; set; }

    public virtual DbSet<MedicoEspecialidad> MedicoEspecialidads { get; set; }

    public virtual DbSet<Paciente> Pacientes { get; set; }

    public virtual DbSet<PagoTransaccion> PagoTransaccions { get; set; }

    public virtual DbSet<Persona> Personas { get; set; }

    public virtual DbSet<RecetaDetalle> RecetaDetalles { get; set; }

    public virtual DbSet<Rol> Rols { get; set; }

    public virtual DbSet<Triaje> Triajes { get; set; }

    public virtual DbSet<Usuario> Usuarios { get; set; }

    protected override void OnModelCreating(ModelBuilder modelBuilder)
    {
        modelBuilder.Entity<Aseguradora>(entity =>
        {
            entity.ToTable("aseguradora");

            entity.HasIndex(e => e.Nombre, "IX_aseguradora_nombre").IsUnique();

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.Activo).HasColumnName("activo");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.Nombre)
                .HasMaxLength(100)
                .HasColumnName("nombre");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");
        });

        modelBuilder.Entity<AtencionDiagnostico>(entity =>
        {
            entity.ToTable("atencion_diagnostico");

            entity.HasIndex(e => new { e.AtencionId, e.Cie10Id }, "IX_atencion_diagnostico_atencion_id_cie10_id").IsUnique();

            entity.HasIndex(e => e.Cie10Id, "IX_atencion_diagnostico_cie10_id");

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.AtencionId).HasColumnName("atencion_id");
            entity.Property(e => e.Cie10Id).HasColumnName("cie10_id");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.Observacion)
                .HasMaxLength(500)
                .HasColumnName("observacion");
            entity.Property(e => e.Principal).HasColumnName("principal");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");

            entity.HasOne(d => d.Atencion).WithMany(p => p.AtencionDiagnosticos)
                .HasForeignKey(d => d.AtencionId)
                .OnDelete(DeleteBehavior.ClientSetNull);

            entity.HasOne(d => d.Cie10).WithMany(p => p.AtencionDiagnosticos)
                .HasForeignKey(d => d.Cie10Id)
                .OnDelete(DeleteBehavior.ClientSetNull);
        });

        modelBuilder.Entity<AtencionMedica>(entity =>
        {
            entity.ToTable("atencion_medica");

            entity.HasIndex(e => e.CitaId, "IX_atencion_medica_cita_id").IsUnique();

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.CitaId).HasColumnName("cita_id");
            entity.Property(e => e.Estado)
                .HasMaxLength(30)
                .HasColumnName("estado");
            entity.Property(e => e.Evolucion)
                .HasMaxLength(1000)
                .HasColumnName("evolucion");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.FechaHoraFin).HasColumnName("fecha_hora_fin");
            entity.Property(e => e.FechaHoraInicio).HasColumnName("fecha_hora_inicio");
            entity.Property(e => e.Tratamiento)
                .HasMaxLength(1000)
                .HasColumnName("tratamiento");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");

            entity.HasOne(d => d.Cita).WithOne(p => p.AtencionMedica)
                .HasForeignKey<AtencionMedica>(d => d.CitaId)
                .OnDelete(DeleteBehavior.ClientSetNull);
        });

        modelBuilder.Entity<Cie10>(entity =>
        {
            entity.ToTable("cie10");

            entity.HasIndex(e => e.Codigo, "IX_cie10_codigo").IsUnique();

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.Activo).HasColumnName("activo");
            entity.Property(e => e.Codigo)
                .HasMaxLength(8)
                .HasColumnName("codigo");
            entity.Property(e => e.Descripcion)
                .HasMaxLength(300)
                .HasColumnName("descripcion");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");
        });

        modelBuilder.Entity<CitaMedica>(entity =>
        {
            entity.ToTable("cita_medica");

            entity.HasIndex(e => e.CodigoCita, "IX_cita_medica_codigo_cita").IsUnique();

            entity.HasIndex(e => e.EspecialidadId, "IX_cita_medica_especialidad_id");

            entity.HasIndex(e => new { e.MedicoId, e.FechaHoraCita }, "IX_cita_medica_medico_id_fecha_hora_cita");

            entity.HasIndex(e => e.PacienteId, "IX_cita_medica_paciente_id");

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.CodigoCita)
                .HasMaxLength(13)
                .HasColumnName("codigo_cita");
            entity.Property(e => e.EspecialidadId).HasColumnName("especialidad_id");
            entity.Property(e => e.Estado)
                .HasMaxLength(30)
                .HasColumnName("estado");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.FechaHoraCita).HasColumnName("fecha_hora_cita");
            entity.Property(e => e.FechaHoraLlegada).HasColumnName("fecha_hora_llegada");
            entity.Property(e => e.MedicoId).HasColumnName("medico_id");
            entity.Property(e => e.MotivoConsulta)
                .HasMaxLength(500)
                .HasColumnName("motivo_consulta");
            entity.Property(e => e.ObservacionCancelacion)
                .HasMaxLength(500)
                .HasColumnName("observacion_cancelacion");
            entity.Property(e => e.PacienteId).HasColumnName("paciente_id");
            entity.Property(e => e.PrecioConsulta)
                .HasColumnType("decimal(21, 2)")
                .HasColumnName("precio_consulta");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");

            entity.HasOne(d => d.Especialidad).WithMany(p => p.CitaMedicas)
                .HasForeignKey(d => d.EspecialidadId)
                .OnDelete(DeleteBehavior.ClientSetNull);

            entity.HasOne(d => d.Medico).WithMany(p => p.CitaMedicas)
                .HasForeignKey(d => d.MedicoId)
                .OnDelete(DeleteBehavior.ClientSetNull);

            entity.HasOne(d => d.Paciente).WithMany(p => p.CitaMedicas)
                .HasForeignKey(d => d.PacienteId)
                .OnDelete(DeleteBehavior.ClientSetNull);
        });

        modelBuilder.Entity<Especialidad>(entity =>
        {
            entity.ToTable("especialidad");

            entity.HasIndex(e => e.Nombre, "IX_especialidad_nombre").IsUnique();

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.Activo).HasColumnName("activo");
            entity.Property(e => e.Descripcion)
                .HasMaxLength(300)
                .HasColumnName("descripcion");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.Nombre)
                .HasMaxLength(100)
                .HasColumnName("nombre");
            entity.Property(e => e.PrecioBase)
                .HasColumnType("decimal(21, 2)")
                .HasColumnName("precio_base");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");
        });

        modelBuilder.Entity<HistorialCitum>(entity =>
        {
            entity.ToTable("historial_cita");

            entity.HasIndex(e => e.CitaId, "IX_historial_cita_cita_id");

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.CitaId).HasColumnName("cita_id");
            entity.Property(e => e.EstadoAnterior)
                .HasMaxLength(30)
                .HasColumnName("estado_anterior");
            entity.Property(e => e.EstadoNuevo)
                .HasMaxLength(30)
                .HasColumnName("estado_nuevo");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.Observacion)
                .HasMaxLength(500)
                .HasColumnName("observacion");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");

            entity.HasOne(d => d.Cita).WithMany(p => p.HistorialCita)
                .HasForeignKey(d => d.CitaId)
                .OnDelete(DeleteBehavior.ClientSetNull);
        });

        modelBuilder.Entity<HorarioMedico>(entity =>
        {
            entity.ToTable("horario_medico");

            entity.HasIndex(e => new { e.MedicoId, e.DiaSemana }, "IX_horario_medico_medico_id_dia_semana");

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.Activo).HasColumnName("activo");
            entity.Property(e => e.Consultorio)
                .HasMaxLength(20)
                .HasColumnName("consultorio");
            entity.Property(e => e.DiaSemana)
                .HasMaxLength(30)
                .HasColumnName("dia_semana");
            entity.Property(e => e.DuracionCitaMinutos).HasColumnName("duracion_cita_minutos");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.HoraFin)
                .HasMaxLength(5)
                .HasColumnName("hora_fin");
            entity.Property(e => e.HoraInicio)
                .HasMaxLength(5)
                .HasColumnName("hora_inicio");
            entity.Property(e => e.MedicoId).HasColumnName("medico_id");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");

            entity.HasOne(d => d.Medico).WithMany(p => p.HorarioMedicos)
                .HasForeignKey(d => d.MedicoId)
                .OnDelete(DeleteBehavior.ClientSetNull);
        });

        modelBuilder.Entity<Medico>(entity =>
        {
            entity.ToTable("medico");

            entity.HasIndex(e => e.CodigoColegiatura, "IX_medico_codigo_colegiatura").IsUnique();

            entity.HasIndex(e => e.PersonaId, "IX_medico_persona_id").IsUnique();

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.Activo).HasColumnName("activo");
            entity.Property(e => e.CodigoColegiatura)
                .HasMaxLength(20)
                .HasColumnName("codigo_colegiatura");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.PersonaId).HasColumnName("persona_id");
            entity.Property(e => e.Rne)
                .HasMaxLength(30)
                .HasColumnName("rne");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");

            entity.HasOne(d => d.Persona).WithOne(p => p.Medico)
                .HasForeignKey<Medico>(d => d.PersonaId)
                .OnDelete(DeleteBehavior.ClientSetNull);
        });

        modelBuilder.Entity<MedicoEspecialidad>(entity =>
        {
            entity.ToTable("medico_especialidad");

            entity.HasIndex(e => e.EspecialidadId, "IX_medico_especialidad_especialidad_id");

            entity.HasIndex(e => new { e.MedicoId, e.EspecialidadId }, "IX_medico_especialidad_medico_id_especialidad_id").IsUnique();

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.Activo).HasColumnName("activo");
            entity.Property(e => e.EspecialidadId).HasColumnName("especialidad_id");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.MedicoId).HasColumnName("medico_id");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");

            entity.HasOne(d => d.Especialidad).WithMany(p => p.MedicoEspecialidads)
                .HasForeignKey(d => d.EspecialidadId)
                .OnDelete(DeleteBehavior.ClientSetNull);

            entity.HasOne(d => d.Medico).WithMany(p => p.MedicoEspecialidads)
                .HasForeignKey(d => d.MedicoId)
                .OnDelete(DeleteBehavior.ClientSetNull);
        });

        modelBuilder.Entity<Paciente>(entity =>
        {
            entity.ToTable("paciente");

            entity.HasIndex(e => e.AseguradoraId, "IX_paciente_aseguradora_id");

            entity.HasIndex(e => e.CodigoPaciente, "IX_paciente_codigo_paciente").IsUnique();

            entity.HasIndex(e => e.PersonaId, "IX_paciente_persona_id").IsUnique();

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.Activo).HasColumnName("activo");
            entity.Property(e => e.Alergias)
                .HasMaxLength(500)
                .HasColumnName("alergias");
            entity.Property(e => e.AseguradoraId).HasColumnName("aseguradora_id");
            entity.Property(e => e.CodigoPaciente)
                .HasMaxLength(13)
                .HasColumnName("codigo_paciente");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.NumeroPoliza)
                .HasMaxLength(40)
                .HasColumnName("numero_poliza");
            entity.Property(e => e.PersonaId).HasColumnName("persona_id");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");

            entity.HasOne(d => d.Aseguradora).WithMany(p => p.Pacientes).HasForeignKey(d => d.AseguradoraId);

            entity.HasOne(d => d.Persona).WithOne(p => p.Paciente)
                .HasForeignKey<Paciente>(d => d.PersonaId)
                .OnDelete(DeleteBehavior.ClientSetNull);
        });

        modelBuilder.Entity<PagoTransaccion>(entity =>
        {
            entity.ToTable("pago_transaccion");

            entity.HasIndex(e => e.CitaId, "IX_pago_transaccion_cita_id");

            entity.HasIndex(e => e.CodigoTransaccion, "IX_pago_transaccion_codigo_transaccion").IsUnique();

            entity.HasIndex(e => e.NumeroComprobante, "IX_pago_transaccion_numero_comprobante").IsUnique();

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.CitaId).HasColumnName("cita_id");
            entity.Property(e => e.CodigoTransaccion)
                .HasMaxLength(19)
                .HasColumnName("codigo_transaccion");
            entity.Property(e => e.EstadoPago)
                .HasMaxLength(30)
                .HasColumnName("estado_pago");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.FechaHoraPago).HasColumnName("fecha_hora_pago");
            entity.Property(e => e.MetodoPago)
                .HasMaxLength(30)
                .HasColumnName("metodo_pago");
            entity.Property(e => e.MontoTotal)
                .HasColumnType("decimal(21, 2)")
                .HasColumnName("monto_total");
            entity.Property(e => e.MotivoAnulacion)
                .HasMaxLength(300)
                .HasColumnName("motivo_anulacion");
            entity.Property(e => e.NumeroComprobante)
                .HasMaxLength(13)
                .HasColumnName("numero_comprobante");
            entity.Property(e => e.NumeroOperacion)
                .HasMaxLength(40)
                .HasColumnName("numero_operacion");
            entity.Property(e => e.RazonSocialCliente)
                .HasMaxLength(150)
                .HasColumnName("razon_social_cliente");
            entity.Property(e => e.RucCliente)
                .HasMaxLength(11)
                .HasColumnName("ruc_cliente");
            entity.Property(e => e.TipoComprobante)
                .HasMaxLength(30)
                .HasColumnName("tipo_comprobante");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");

            entity.HasOne(d => d.Cita).WithMany(p => p.PagoTransaccions)
                .HasForeignKey(d => d.CitaId)
                .OnDelete(DeleteBehavior.ClientSetNull);
        });

        modelBuilder.Entity<Persona>(entity =>
        {
            entity.ToTable("persona");

            entity.HasIndex(e => new { e.TipoDocumento, e.NumeroDocumento }, "IX_persona_tipo_documento_numero_documento").IsUnique();

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.Apellidos)
                .HasMaxLength(100)
                .HasColumnName("apellidos");
            entity.Property(e => e.Direccion)
                .HasMaxLength(200)
                .HasColumnName("direccion");
            entity.Property(e => e.Email)
                .HasMaxLength(120)
                .HasColumnName("email");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.FechaNacimiento).HasColumnName("fecha_nacimiento");
            entity.Property(e => e.Nombres)
                .HasMaxLength(100)
                .HasColumnName("nombres");
            entity.Property(e => e.NumeroDocumento)
                .HasMaxLength(15)
                .HasColumnName("numero_documento");
            entity.Property(e => e.Sexo)
                .HasMaxLength(30)
                .HasColumnName("sexo");
            entity.Property(e => e.Telefono)
                .HasMaxLength(20)
                .HasColumnName("telefono");
            entity.Property(e => e.TipoDocumento)
                .HasMaxLength(30)
                .HasColumnName("tipo_documento");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");
        });

        modelBuilder.Entity<RecetaDetalle>(entity =>
        {
            entity.ToTable("receta_detalle");

            entity.HasIndex(e => e.AtencionId, "IX_receta_detalle_atencion_id");

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.AtencionId).HasColumnName("atencion_id");
            entity.Property(e => e.Dosis)
                .HasMaxLength(50)
                .HasColumnName("dosis");
            entity.Property(e => e.DuracionDias).HasColumnName("duracion_dias");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.Frecuencia)
                .HasMaxLength(50)
                .HasColumnName("frecuencia");
            entity.Property(e => e.Indicaciones)
                .HasMaxLength(500)
                .HasColumnName("indicaciones");
            entity.Property(e => e.Medicamento)
                .HasMaxLength(150)
                .HasColumnName("medicamento");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");

            entity.HasOne(d => d.Atencion).WithMany(p => p.RecetaDetalles)
                .HasForeignKey(d => d.AtencionId)
                .OnDelete(DeleteBehavior.ClientSetNull);
        });

        modelBuilder.Entity<Rol>(entity =>
        {
            entity.ToTable("rol");

            entity.HasIndex(e => e.Nombre, "IX_rol_nombre").IsUnique();

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.Activo).HasColumnName("activo");
            entity.Property(e => e.Descripcion)
                .HasMaxLength(200)
                .HasColumnName("descripcion");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.Nombre)
                .HasMaxLength(30)
                .HasColumnName("nombre");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");
        });

        modelBuilder.Entity<Triaje>(entity =>
        {
            entity.ToTable("triaje");

            entity.HasIndex(e => e.CitaId, "IX_triaje_cita_id").IsUnique();

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.CitaId).HasColumnName("cita_id");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.FechaHoraTriaje).HasColumnName("fecha_hora_triaje");
            entity.Property(e => e.FrecuenciaCardiaca).HasColumnName("frecuencia_cardiaca");
            entity.Property(e => e.FrecuenciaRespiratoria).HasColumnName("frecuencia_respiratoria");
            entity.Property(e => e.PesoKg)
                .HasColumnType("decimal(21, 2)")
                .HasColumnName("peso_kg");
            entity.Property(e => e.PresionArterial)
                .HasMaxLength(20)
                .HasColumnName("presion_arterial");
            entity.Property(e => e.Prioridad)
                .HasMaxLength(30)
                .HasColumnName("prioridad");
            entity.Property(e => e.SaturacionOxigeno).HasColumnName("saturacion_oxigeno");
            entity.Property(e => e.Sintomas)
                .HasMaxLength(500)
                .HasColumnName("sintomas");
            entity.Property(e => e.TallaCm)
                .HasColumnType("decimal(21, 2)")
                .HasColumnName("talla_cm");
            entity.Property(e => e.Temperatura)
                .HasColumnType("decimal(21, 2)")
                .HasColumnName("temperatura");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");

            entity.HasOne(d => d.Cita).WithOne(p => p.Triaje)
                .HasForeignKey<Triaje>(d => d.CitaId)
                .OnDelete(DeleteBehavior.ClientSetNull);
        });

        modelBuilder.Entity<Usuario>(entity =>
        {
            entity.ToTable("usuario");

            entity.HasIndex(e => e.PersonaId, "IX_usuario_persona_id").IsUnique();

            entity.HasIndex(e => e.RefreshTokenHash, "IX_usuario_refresh_token_hash");

            entity.HasIndex(e => e.RolId, "IX_usuario_rol_id");

            entity.HasIndex(e => e.Username, "IX_usuario_username").IsUnique();

            entity.Property(e => e.Id).HasColumnName("id");
            entity.Property(e => e.Activo).HasColumnName("activo");
            entity.Property(e => e.BloqueadoHasta).HasColumnName("bloqueado_hasta");
            entity.Property(e => e.ContrasenaHash)
                .HasMaxLength(100)
                .HasColumnName("contrasena_hash");
            entity.Property(e => e.FechaActualizacion).HasColumnName("fecha_actualizacion");
            entity.Property(e => e.FechaCreacion).HasColumnName("fecha_creacion");
            entity.Property(e => e.IntentosFallidos).HasColumnName("intentos_fallidos");
            entity.Property(e => e.PersonaId).HasColumnName("persona_id");
            entity.Property(e => e.RefreshTokenExpira).HasColumnName("refresh_token_expira");
            entity.Property(e => e.RefreshTokenHash)
                .HasMaxLength(100)
                .HasColumnName("refresh_token_hash");
            entity.Property(e => e.RolId).HasColumnName("rol_id");
            entity.Property(e => e.UltimoAcceso).HasColumnName("ultimo_acceso");
            entity.Property(e => e.Username)
                .HasMaxLength(50)
                .HasColumnName("username");
            entity.Property(e => e.UsuarioActualizacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_actualizacion");
            entity.Property(e => e.UsuarioCreacion)
                .HasMaxLength(50)
                .HasColumnName("usuario_creacion");

            entity.HasOne(d => d.Persona).WithOne(p => p.Usuario)
                .HasForeignKey<Usuario>(d => d.PersonaId)
                .OnDelete(DeleteBehavior.ClientSetNull);

            entity.HasOne(d => d.Rol).WithMany(p => p.Usuarios)
                .HasForeignKey(d => d.RolId)
                .OnDelete(DeleteBehavior.ClientSetNull);
        });

        OnModelCreatingPartial(modelBuilder);
    }

    partial void OnModelCreatingPartial(ModelBuilder modelBuilder);
}
