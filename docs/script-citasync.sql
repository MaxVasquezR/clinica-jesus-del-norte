/*
 * CitaSync - Clínica Jesús del Norte
 * Script de la base de datos en SQL Server (modelo de docs/citasync.jdl).
 * Generado con: dotnet ef migrations script --idempotent --project src/ClinicaJesusDelNorte.API -o docs/script-citasync.sql
 * Es idempotente: se puede ejecutar varias veces. La API aplica lo mismo al arrancar.
 * Los datos de demostración los carga la API al primer arranque.
 */
IF DB_ID(N'CitaSyncClinica') IS NULL
    CREATE DATABASE CitaSyncClinica;
GO

USE CitaSyncClinica;
GO

IF OBJECT_ID(N'[__EFMigrationsHistory]') IS NULL
BEGIN
    CREATE TABLE [__EFMigrationsHistory] (
        [MigrationId] nvarchar(150) NOT NULL,
        [ProductVersion] nvarchar(32) NOT NULL,
        CONSTRAINT [PK___EFMigrationsHistory] PRIMARY KEY ([MigrationId])
    );
END;
GO

BEGIN TRANSACTION;
IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [aseguradora] (
        [id] int NOT NULL IDENTITY,
        [nombre] nvarchar(100) NOT NULL,
        [activo] bit NOT NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_aseguradora] PRIMARY KEY ([id])
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [cie10] (
        [id] int NOT NULL IDENTITY,
        [codigo] nvarchar(8) NOT NULL,
        [descripcion] nvarchar(300) NOT NULL,
        [activo] bit NOT NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_cie10] PRIMARY KEY ([id])
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [especialidad] (
        [id] int NOT NULL IDENTITY,
        [nombre] nvarchar(100) NOT NULL,
        [descripcion] nvarchar(300) NULL,
        [precio_base] decimal(21,2) NOT NULL,
        [activo] bit NOT NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_especialidad] PRIMARY KEY ([id]),
        CONSTRAINT [ck_especialidad_precio_base] CHECK (precio_base >= 0)
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [persona] (
        [id] int NOT NULL IDENTITY,
        [tipo_documento] nvarchar(30) NOT NULL,
        [numero_documento] nvarchar(15) NOT NULL,
        [nombres] nvarchar(100) NOT NULL,
        [apellidos] nvarchar(100) NOT NULL,
        [fecha_nacimiento] date NULL,
        [sexo] nvarchar(30) NULL,
        [telefono] nvarchar(20) NULL,
        [email] nvarchar(120) NULL,
        [direccion] nvarchar(200) NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_persona] PRIMARY KEY ([id])
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [rol] (
        [id] int NOT NULL IDENTITY,
        [nombre] nvarchar(30) NOT NULL,
        [descripcion] nvarchar(200) NULL,
        [activo] bit NOT NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_rol] PRIMARY KEY ([id])
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [medico] (
        [id] int NOT NULL IDENTITY,
        [persona_id] int NOT NULL,
        [codigo_colegiatura] nvarchar(20) NOT NULL,
        [rne] nvarchar(30) NULL,
        [activo] bit NOT NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_medico] PRIMARY KEY ([id]),
        CONSTRAINT [FK_medico_persona_persona_id] FOREIGN KEY ([persona_id]) REFERENCES [persona] ([id]) ON DELETE NO ACTION
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [paciente] (
        [id] int NOT NULL IDENTITY,
        [persona_id] int NOT NULL,
        [codigo_paciente] nvarchar(13) NOT NULL,
        [aseguradora_id] int NULL,
        [numero_poliza] nvarchar(40) NULL,
        [alergias] nvarchar(500) NULL,
        [activo] bit NOT NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_paciente] PRIMARY KEY ([id]),
        CONSTRAINT [FK_paciente_aseguradora_aseguradora_id] FOREIGN KEY ([aseguradora_id]) REFERENCES [aseguradora] ([id]) ON DELETE NO ACTION,
        CONSTRAINT [FK_paciente_persona_persona_id] FOREIGN KEY ([persona_id]) REFERENCES [persona] ([id]) ON DELETE NO ACTION
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [usuario] (
        [id] int NOT NULL IDENTITY,
        [persona_id] int NOT NULL,
        [rol_id] int NOT NULL,
        [username] nvarchar(50) NOT NULL,
        [contrasena_hash] nvarchar(100) NOT NULL,
        [activo] bit NOT NULL,
        [intentos_fallidos] int NOT NULL,
        [bloqueado_hasta] datetime2 NULL,
        [ultimo_acceso] datetime2 NULL,
        [refresh_token_hash] nvarchar(100) NULL,
        [refresh_token_expira] datetime2 NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_usuario] PRIMARY KEY ([id]),
        CONSTRAINT [ck_usuario_intentos_fallidos] CHECK (intentos_fallidos >= 0),
        CONSTRAINT [FK_usuario_persona_persona_id] FOREIGN KEY ([persona_id]) REFERENCES [persona] ([id]) ON DELETE NO ACTION,
        CONSTRAINT [FK_usuario_rol_rol_id] FOREIGN KEY ([rol_id]) REFERENCES [rol] ([id]) ON DELETE NO ACTION
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [horario_medico] (
        [id] int NOT NULL IDENTITY,
        [medico_id] int NOT NULL,
        [dia_semana] nvarchar(30) NOT NULL,
        [hora_inicio] nvarchar(5) NOT NULL,
        [hora_fin] nvarchar(5) NOT NULL,
        [duracion_cita_minutos] int NOT NULL,
        [consultorio] nvarchar(20) NULL,
        [activo] bit NOT NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_horario_medico] PRIMARY KEY ([id]),
        CONSTRAINT [ck_horario_medico_duracion] CHECK (duracion_cita_minutos BETWEEN 5 AND 240),
        CONSTRAINT [ck_horario_medico_rango] CHECK (hora_inicio < hora_fin),
        CONSTRAINT [FK_horario_medico_medico_medico_id] FOREIGN KEY ([medico_id]) REFERENCES [medico] ([id]) ON DELETE NO ACTION
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [medico_especialidad] (
        [id] int NOT NULL IDENTITY,
        [medico_id] int NOT NULL,
        [especialidad_id] int NOT NULL,
        [activo] bit NOT NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_medico_especialidad] PRIMARY KEY ([id]),
        CONSTRAINT [FK_medico_especialidad_especialidad_especialidad_id] FOREIGN KEY ([especialidad_id]) REFERENCES [especialidad] ([id]) ON DELETE NO ACTION,
        CONSTRAINT [FK_medico_especialidad_medico_medico_id] FOREIGN KEY ([medico_id]) REFERENCES [medico] ([id]) ON DELETE NO ACTION
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [cita_medica] (
        [id] int NOT NULL IDENTITY,
        [codigo_cita] nvarchar(13) NOT NULL,
        [paciente_id] int NOT NULL,
        [medico_id] int NOT NULL,
        [especialidad_id] int NOT NULL,
        [fecha_hora_cita] datetime2 NOT NULL,
        [motivo_consulta] nvarchar(500) NULL,
        [precio_consulta] decimal(21,2) NOT NULL,
        [estado] nvarchar(30) NOT NULL,
        [fecha_hora_llegada] datetime2 NULL,
        [observacion_cancelacion] nvarchar(500) NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_cita_medica] PRIMARY KEY ([id]),
        CONSTRAINT [ck_cita_medica_precio] CHECK (precio_consulta >= 0),
        CONSTRAINT [FK_cita_medica_especialidad_especialidad_id] FOREIGN KEY ([especialidad_id]) REFERENCES [especialidad] ([id]) ON DELETE NO ACTION,
        CONSTRAINT [FK_cita_medica_medico_medico_id] FOREIGN KEY ([medico_id]) REFERENCES [medico] ([id]) ON DELETE NO ACTION,
        CONSTRAINT [FK_cita_medica_paciente_paciente_id] FOREIGN KEY ([paciente_id]) REFERENCES [paciente] ([id]) ON DELETE NO ACTION
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [atencion_medica] (
        [id] int NOT NULL IDENTITY,
        [cita_id] int NOT NULL,
        [fecha_hora_inicio] datetime2 NOT NULL,
        [fecha_hora_fin] datetime2 NULL,
        [evolucion] nvarchar(1000) NULL,
        [tratamiento] nvarchar(1000) NULL,
        [estado] nvarchar(30) NOT NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_atencion_medica] PRIMARY KEY ([id]),
        CONSTRAINT [FK_atencion_medica_cita_medica_cita_id] FOREIGN KEY ([cita_id]) REFERENCES [cita_medica] ([id]) ON DELETE NO ACTION
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [historial_cita] (
        [id] int NOT NULL IDENTITY,
        [cita_id] int NOT NULL,
        [estado_anterior] nvarchar(30) NULL,
        [estado_nuevo] nvarchar(30) NOT NULL,
        [observacion] nvarchar(500) NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_historial_cita] PRIMARY KEY ([id]),
        CONSTRAINT [FK_historial_cita_cita_medica_cita_id] FOREIGN KEY ([cita_id]) REFERENCES [cita_medica] ([id]) ON DELETE NO ACTION
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [pago_transaccion] (
        [id] int NOT NULL IDENTITY,
        [cita_id] int NOT NULL,
        [codigo_transaccion] nvarchar(19) NOT NULL,
        [monto_total] decimal(21,2) NOT NULL,
        [metodo_pago] nvarchar(30) NOT NULL,
        [estado_pago] nvarchar(30) NOT NULL,
        [numero_operacion] nvarchar(40) NULL,
        [tipo_comprobante] nvarchar(30) NOT NULL,
        [numero_comprobante] nvarchar(13) NOT NULL,
        [ruc_cliente] nvarchar(11) NULL,
        [razon_social_cliente] nvarchar(150) NULL,
        [motivo_anulacion] nvarchar(300) NULL,
        [fecha_hora_pago] datetime2 NOT NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_pago_transaccion] PRIMARY KEY ([id]),
        CONSTRAINT [ck_pago_transaccion_monto] CHECK (monto_total > 0),
        CONSTRAINT [FK_pago_transaccion_cita_medica_cita_id] FOREIGN KEY ([cita_id]) REFERENCES [cita_medica] ([id]) ON DELETE NO ACTION
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [triaje] (
        [id] int NOT NULL IDENTITY,
        [cita_id] int NOT NULL,
        [fecha_hora_triaje] datetime2 NOT NULL,
        [sintomas] nvarchar(500) NULL,
        [presion_arterial] nvarchar(20) NULL,
        [frecuencia_cardiaca] int NULL,
        [frecuencia_respiratoria] int NULL,
        [saturacion_oxigeno] int NULL,
        [temperatura] decimal(21,2) NULL,
        [peso_kg] decimal(21,2) NULL,
        [talla_cm] decimal(21,2) NULL,
        [prioridad] nvarchar(30) NOT NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_triaje] PRIMARY KEY ([id]),
        CONSTRAINT [FK_triaje_cita_medica_cita_id] FOREIGN KEY ([cita_id]) REFERENCES [cita_medica] ([id]) ON DELETE NO ACTION
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [atencion_diagnostico] (
        [id] int NOT NULL IDENTITY,
        [atencion_id] int NOT NULL,
        [cie10_id] int NOT NULL,
        [principal] bit NOT NULL,
        [observacion] nvarchar(500) NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_atencion_diagnostico] PRIMARY KEY ([id]),
        CONSTRAINT [FK_atencion_diagnostico_atencion_medica_atencion_id] FOREIGN KEY ([atencion_id]) REFERENCES [atencion_medica] ([id]) ON DELETE NO ACTION,
        CONSTRAINT [FK_atencion_diagnostico_cie10_cie10_id] FOREIGN KEY ([cie10_id]) REFERENCES [cie10] ([id]) ON DELETE NO ACTION
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE TABLE [receta_detalle] (
        [id] int NOT NULL IDENTITY,
        [atencion_id] int NOT NULL,
        [medicamento] nvarchar(150) NOT NULL,
        [dosis] nvarchar(50) NOT NULL,
        [frecuencia] nvarchar(50) NOT NULL,
        [duracion_dias] int NOT NULL,
        [indicaciones] nvarchar(500) NULL,
        [fecha_creacion] datetime2 NOT NULL,
        [usuario_creacion] nvarchar(50) NOT NULL,
        [fecha_actualizacion] datetime2 NULL,
        [usuario_actualizacion] nvarchar(50) NULL,
        CONSTRAINT [PK_receta_detalle] PRIMARY KEY ([id]),
        CONSTRAINT [ck_receta_detalle_duracion] CHECK (duracion_dias BETWEEN 1 AND 365),
        CONSTRAINT [FK_receta_detalle_atencion_medica_atencion_id] FOREIGN KEY ([atencion_id]) REFERENCES [atencion_medica] ([id]) ON DELETE NO ACTION
    );
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_aseguradora_nombre] ON [aseguradora] ([nombre]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_atencion_diagnostico_atencion_id_cie10_id] ON [atencion_diagnostico] ([atencion_id], [cie10_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE INDEX [IX_atencion_diagnostico_cie10_id] ON [atencion_diagnostico] ([cie10_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_atencion_medica_cita_id] ON [atencion_medica] ([cita_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_cie10_codigo] ON [cie10] ([codigo]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_cita_medica_codigo_cita] ON [cita_medica] ([codigo_cita]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE INDEX [IX_cita_medica_especialidad_id] ON [cita_medica] ([especialidad_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE INDEX [IX_cita_medica_medico_id_fecha_hora_cita] ON [cita_medica] ([medico_id], [fecha_hora_cita]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE INDEX [IX_cita_medica_paciente_id] ON [cita_medica] ([paciente_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_especialidad_nombre] ON [especialidad] ([nombre]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE INDEX [IX_historial_cita_cita_id] ON [historial_cita] ([cita_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE INDEX [IX_horario_medico_medico_id_dia_semana] ON [horario_medico] ([medico_id], [dia_semana]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_medico_codigo_colegiatura] ON [medico] ([codigo_colegiatura]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_medico_persona_id] ON [medico] ([persona_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE INDEX [IX_medico_especialidad_especialidad_id] ON [medico_especialidad] ([especialidad_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_medico_especialidad_medico_id_especialidad_id] ON [medico_especialidad] ([medico_id], [especialidad_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE INDEX [IX_paciente_aseguradora_id] ON [paciente] ([aseguradora_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_paciente_codigo_paciente] ON [paciente] ([codigo_paciente]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_paciente_persona_id] ON [paciente] ([persona_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE INDEX [IX_pago_transaccion_cita_id] ON [pago_transaccion] ([cita_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_pago_transaccion_codigo_transaccion] ON [pago_transaccion] ([codigo_transaccion]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_pago_transaccion_numero_comprobante] ON [pago_transaccion] ([numero_comprobante]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_persona_tipo_documento_numero_documento] ON [persona] ([tipo_documento], [numero_documento]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE INDEX [IX_receta_detalle_atencion_id] ON [receta_detalle] ([atencion_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_rol_nombre] ON [rol] ([nombre]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_triaje_cita_id] ON [triaje] ([cita_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_usuario_persona_id] ON [usuario] ([persona_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE INDEX [IX_usuario_refresh_token_hash] ON [usuario] ([refresh_token_hash]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE INDEX [IX_usuario_rol_id] ON [usuario] ([rol_id]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    CREATE UNIQUE INDEX [IX_usuario_username] ON [usuario] ([username]);
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210518_Inicial'
)
BEGIN
    INSERT INTO [__EFMigrationsHistory] ([MigrationId], [ProductVersion])
    VALUES (N'20261128210518_Inicial', N'9.0.0');
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210554_ProcedimientoResumenCitas'
)
BEGIN
    EXEC(N'CREATE OR ALTER PROCEDURE dbo.sp_resumen_citas_por_medico
        @desde DATETIME2,
        @hasta DATETIME2
    AS
    BEGIN
        SET NOCOUNT ON;

        SELECT
            m.id AS MedicoId,
            CONCAT(p.nombres, '' '', p.apellidos) AS Medico,
            m.codigo_colegiatura AS CodigoColegiatura,
            COUNT(c.id) AS TotalCitas,
            SUM(CASE WHEN c.estado = ''FINALIZADA'' THEN 1 ELSE 0 END) AS Finalizadas,
            SUM(CASE WHEN c.estado = ''CANCELADA'' THEN 1 ELSE 0 END) AS Canceladas,
            SUM(CASE WHEN c.estado = ''NO_ASISTIO'' THEN 1 ELSE 0 END) AS NoAsistio,
            CAST(ISNULL(SUM(pg.monto_total), 0) AS DECIMAL(21, 2)) AS Recaudado
        FROM dbo.medico m
        INNER JOIN dbo.persona p ON p.id = m.persona_id
        LEFT JOIN dbo.cita_medica c
            ON c.medico_id = m.id
           AND c.fecha_hora_cita >= @desde
           AND c.fecha_hora_cita < @hasta
        LEFT JOIN dbo.pago_transaccion pg
            ON pg.cita_id = c.id
           AND pg.estado_pago = ''PAGADO''
        WHERE m.activo = 1
        GROUP BY m.id, p.nombres, p.apellidos, m.codigo_colegiatura
        ORDER BY TotalCitas DESC, Medico;
    END');
END;

IF NOT EXISTS (
    SELECT * FROM [__EFMigrationsHistory]
    WHERE [MigrationId] = N'20261128210554_ProcedimientoResumenCitas'
)
BEGIN
    INSERT INTO [__EFMigrationsHistory] ([MigrationId], [ProductVersion])
    VALUES (N'20261128210554_ProcedimientoResumenCitas', N'9.0.0');
END;

COMMIT;
GO

