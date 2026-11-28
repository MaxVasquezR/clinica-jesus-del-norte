using System;
using Microsoft.EntityFrameworkCore.Migrations;

#nullable disable

namespace ClinicaJesusDelNorte.API.Data.Migrations
{
    /// <inheritdoc />
    public partial class Inicial : Migration
    {
        /// <inheritdoc />
        protected override void Up(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.CreateTable(
                name: "aseguradora",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    nombre = table.Column<string>(type: "nvarchar(100)", maxLength: 100, nullable: false),
                    activo = table.Column<bool>(type: "bit", nullable: false),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_aseguradora", x => x.id);
                });

            migrationBuilder.CreateTable(
                name: "cie10",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    codigo = table.Column<string>(type: "nvarchar(8)", maxLength: 8, nullable: false),
                    descripcion = table.Column<string>(type: "nvarchar(300)", maxLength: 300, nullable: false),
                    activo = table.Column<bool>(type: "bit", nullable: false),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_cie10", x => x.id);
                });

            migrationBuilder.CreateTable(
                name: "especialidad",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    nombre = table.Column<string>(type: "nvarchar(100)", maxLength: 100, nullable: false),
                    descripcion = table.Column<string>(type: "nvarchar(300)", maxLength: 300, nullable: true),
                    precio_base = table.Column<decimal>(type: "decimal(21,2)", precision: 21, scale: 2, nullable: false),
                    activo = table.Column<bool>(type: "bit", nullable: false),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_especialidad", x => x.id);
                    table.CheckConstraint("ck_especialidad_precio_base", "precio_base >= 0");
                });

            migrationBuilder.CreateTable(
                name: "persona",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    tipo_documento = table.Column<string>(type: "nvarchar(30)", maxLength: 30, nullable: false),
                    numero_documento = table.Column<string>(type: "nvarchar(15)", maxLength: 15, nullable: false),
                    nombres = table.Column<string>(type: "nvarchar(100)", maxLength: 100, nullable: false),
                    apellidos = table.Column<string>(type: "nvarchar(100)", maxLength: 100, nullable: false),
                    fecha_nacimiento = table.Column<DateTime>(type: "date", nullable: true),
                    sexo = table.Column<string>(type: "nvarchar(30)", maxLength: 30, nullable: true),
                    telefono = table.Column<string>(type: "nvarchar(20)", maxLength: 20, nullable: true),
                    email = table.Column<string>(type: "nvarchar(120)", maxLength: 120, nullable: true),
                    direccion = table.Column<string>(type: "nvarchar(200)", maxLength: 200, nullable: true),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_persona", x => x.id);
                });

            migrationBuilder.CreateTable(
                name: "rol",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    nombre = table.Column<string>(type: "nvarchar(30)", maxLength: 30, nullable: false),
                    descripcion = table.Column<string>(type: "nvarchar(200)", maxLength: 200, nullable: true),
                    activo = table.Column<bool>(type: "bit", nullable: false),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_rol", x => x.id);
                });

            migrationBuilder.CreateTable(
                name: "medico",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    persona_id = table.Column<int>(type: "int", nullable: false),
                    codigo_colegiatura = table.Column<string>(type: "nvarchar(20)", maxLength: 20, nullable: false),
                    rne = table.Column<string>(type: "nvarchar(30)", maxLength: 30, nullable: true),
                    activo = table.Column<bool>(type: "bit", nullable: false),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_medico", x => x.id);
                    table.ForeignKey(
                        name: "FK_medico_persona_persona_id",
                        column: x => x.persona_id,
                        principalTable: "persona",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "paciente",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    persona_id = table.Column<int>(type: "int", nullable: false),
                    codigo_paciente = table.Column<string>(type: "nvarchar(13)", maxLength: 13, nullable: false),
                    aseguradora_id = table.Column<int>(type: "int", nullable: true),
                    numero_poliza = table.Column<string>(type: "nvarchar(40)", maxLength: 40, nullable: true),
                    alergias = table.Column<string>(type: "nvarchar(500)", maxLength: 500, nullable: true),
                    activo = table.Column<bool>(type: "bit", nullable: false),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_paciente", x => x.id);
                    table.ForeignKey(
                        name: "FK_paciente_aseguradora_aseguradora_id",
                        column: x => x.aseguradora_id,
                        principalTable: "aseguradora",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                    table.ForeignKey(
                        name: "FK_paciente_persona_persona_id",
                        column: x => x.persona_id,
                        principalTable: "persona",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "usuario",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    persona_id = table.Column<int>(type: "int", nullable: false),
                    rol_id = table.Column<int>(type: "int", nullable: false),
                    username = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    contrasena_hash = table.Column<string>(type: "nvarchar(100)", maxLength: 100, nullable: false),
                    activo = table.Column<bool>(type: "bit", nullable: false),
                    intentos_fallidos = table.Column<int>(type: "int", nullable: false),
                    bloqueado_hasta = table.Column<DateTime>(type: "datetime2", nullable: true),
                    ultimo_acceso = table.Column<DateTime>(type: "datetime2", nullable: true),
                    refresh_token_hash = table.Column<string>(type: "nvarchar(100)", maxLength: 100, nullable: true),
                    refresh_token_expira = table.Column<DateTime>(type: "datetime2", nullable: true),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_usuario", x => x.id);
                    table.CheckConstraint("ck_usuario_intentos_fallidos", "intentos_fallidos >= 0");
                    table.ForeignKey(
                        name: "FK_usuario_persona_persona_id",
                        column: x => x.persona_id,
                        principalTable: "persona",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                    table.ForeignKey(
                        name: "FK_usuario_rol_rol_id",
                        column: x => x.rol_id,
                        principalTable: "rol",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "horario_medico",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    medico_id = table.Column<int>(type: "int", nullable: false),
                    dia_semana = table.Column<string>(type: "nvarchar(30)", maxLength: 30, nullable: false),
                    hora_inicio = table.Column<string>(type: "nvarchar(5)", maxLength: 5, nullable: false),
                    hora_fin = table.Column<string>(type: "nvarchar(5)", maxLength: 5, nullable: false),
                    duracion_cita_minutos = table.Column<int>(type: "int", nullable: false),
                    consultorio = table.Column<string>(type: "nvarchar(20)", maxLength: 20, nullable: true),
                    activo = table.Column<bool>(type: "bit", nullable: false),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_horario_medico", x => x.id);
                    table.CheckConstraint("ck_horario_medico_duracion", "duracion_cita_minutos BETWEEN 5 AND 240");
                    table.CheckConstraint("ck_horario_medico_rango", "hora_inicio < hora_fin");
                    table.ForeignKey(
                        name: "FK_horario_medico_medico_medico_id",
                        column: x => x.medico_id,
                        principalTable: "medico",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "medico_especialidad",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    medico_id = table.Column<int>(type: "int", nullable: false),
                    especialidad_id = table.Column<int>(type: "int", nullable: false),
                    activo = table.Column<bool>(type: "bit", nullable: false),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_medico_especialidad", x => x.id);
                    table.ForeignKey(
                        name: "FK_medico_especialidad_especialidad_especialidad_id",
                        column: x => x.especialidad_id,
                        principalTable: "especialidad",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                    table.ForeignKey(
                        name: "FK_medico_especialidad_medico_medico_id",
                        column: x => x.medico_id,
                        principalTable: "medico",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "cita_medica",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    codigo_cita = table.Column<string>(type: "nvarchar(13)", maxLength: 13, nullable: false),
                    paciente_id = table.Column<int>(type: "int", nullable: false),
                    medico_id = table.Column<int>(type: "int", nullable: false),
                    especialidad_id = table.Column<int>(type: "int", nullable: false),
                    fecha_hora_cita = table.Column<DateTime>(type: "datetime2", nullable: false),
                    motivo_consulta = table.Column<string>(type: "nvarchar(500)", maxLength: 500, nullable: true),
                    precio_consulta = table.Column<decimal>(type: "decimal(21,2)", precision: 21, scale: 2, nullable: false),
                    estado = table.Column<string>(type: "nvarchar(30)", maxLength: 30, nullable: false),
                    fecha_hora_llegada = table.Column<DateTime>(type: "datetime2", nullable: true),
                    observacion_cancelacion = table.Column<string>(type: "nvarchar(500)", maxLength: 500, nullable: true),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_cita_medica", x => x.id);
                    table.CheckConstraint("ck_cita_medica_precio", "precio_consulta >= 0");
                    table.ForeignKey(
                        name: "FK_cita_medica_especialidad_especialidad_id",
                        column: x => x.especialidad_id,
                        principalTable: "especialidad",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                    table.ForeignKey(
                        name: "FK_cita_medica_medico_medico_id",
                        column: x => x.medico_id,
                        principalTable: "medico",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                    table.ForeignKey(
                        name: "FK_cita_medica_paciente_paciente_id",
                        column: x => x.paciente_id,
                        principalTable: "paciente",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "atencion_medica",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    cita_id = table.Column<int>(type: "int", nullable: false),
                    fecha_hora_inicio = table.Column<DateTime>(type: "datetime2", nullable: false),
                    fecha_hora_fin = table.Column<DateTime>(type: "datetime2", nullable: true),
                    evolucion = table.Column<string>(type: "nvarchar(1000)", maxLength: 1000, nullable: true),
                    tratamiento = table.Column<string>(type: "nvarchar(1000)", maxLength: 1000, nullable: true),
                    estado = table.Column<string>(type: "nvarchar(30)", maxLength: 30, nullable: false),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_atencion_medica", x => x.id);
                    table.ForeignKey(
                        name: "FK_atencion_medica_cita_medica_cita_id",
                        column: x => x.cita_id,
                        principalTable: "cita_medica",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "historial_cita",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    cita_id = table.Column<int>(type: "int", nullable: false),
                    estado_anterior = table.Column<string>(type: "nvarchar(30)", maxLength: 30, nullable: true),
                    estado_nuevo = table.Column<string>(type: "nvarchar(30)", maxLength: 30, nullable: false),
                    observacion = table.Column<string>(type: "nvarchar(500)", maxLength: 500, nullable: true),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_historial_cita", x => x.id);
                    table.ForeignKey(
                        name: "FK_historial_cita_cita_medica_cita_id",
                        column: x => x.cita_id,
                        principalTable: "cita_medica",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "pago_transaccion",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    cita_id = table.Column<int>(type: "int", nullable: false),
                    codigo_transaccion = table.Column<string>(type: "nvarchar(19)", maxLength: 19, nullable: false),
                    monto_total = table.Column<decimal>(type: "decimal(21,2)", precision: 21, scale: 2, nullable: false),
                    metodo_pago = table.Column<string>(type: "nvarchar(30)", maxLength: 30, nullable: false),
                    estado_pago = table.Column<string>(type: "nvarchar(30)", maxLength: 30, nullable: false),
                    numero_operacion = table.Column<string>(type: "nvarchar(40)", maxLength: 40, nullable: true),
                    tipo_comprobante = table.Column<string>(type: "nvarchar(30)", maxLength: 30, nullable: false),
                    numero_comprobante = table.Column<string>(type: "nvarchar(13)", maxLength: 13, nullable: false),
                    ruc_cliente = table.Column<string>(type: "nvarchar(11)", maxLength: 11, nullable: true),
                    razon_social_cliente = table.Column<string>(type: "nvarchar(150)", maxLength: 150, nullable: true),
                    motivo_anulacion = table.Column<string>(type: "nvarchar(300)", maxLength: 300, nullable: true),
                    fecha_hora_pago = table.Column<DateTime>(type: "datetime2", nullable: false),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_pago_transaccion", x => x.id);
                    table.CheckConstraint("ck_pago_transaccion_monto", "monto_total > 0");
                    table.ForeignKey(
                        name: "FK_pago_transaccion_cita_medica_cita_id",
                        column: x => x.cita_id,
                        principalTable: "cita_medica",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "triaje",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    cita_id = table.Column<int>(type: "int", nullable: false),
                    fecha_hora_triaje = table.Column<DateTime>(type: "datetime2", nullable: false),
                    sintomas = table.Column<string>(type: "nvarchar(500)", maxLength: 500, nullable: true),
                    presion_arterial = table.Column<string>(type: "nvarchar(20)", maxLength: 20, nullable: true),
                    frecuencia_cardiaca = table.Column<int>(type: "int", nullable: true),
                    frecuencia_respiratoria = table.Column<int>(type: "int", nullable: true),
                    saturacion_oxigeno = table.Column<int>(type: "int", nullable: true),
                    temperatura = table.Column<decimal>(type: "decimal(21,2)", precision: 21, scale: 2, nullable: true),
                    peso_kg = table.Column<decimal>(type: "decimal(21,2)", precision: 21, scale: 2, nullable: true),
                    talla_cm = table.Column<decimal>(type: "decimal(21,2)", precision: 21, scale: 2, nullable: true),
                    prioridad = table.Column<string>(type: "nvarchar(30)", maxLength: 30, nullable: false),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_triaje", x => x.id);
                    table.ForeignKey(
                        name: "FK_triaje_cita_medica_cita_id",
                        column: x => x.cita_id,
                        principalTable: "cita_medica",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "atencion_diagnostico",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    atencion_id = table.Column<int>(type: "int", nullable: false),
                    cie10_id = table.Column<int>(type: "int", nullable: false),
                    principal = table.Column<bool>(type: "bit", nullable: false),
                    observacion = table.Column<string>(type: "nvarchar(500)", maxLength: 500, nullable: true),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_atencion_diagnostico", x => x.id);
                    table.ForeignKey(
                        name: "FK_atencion_diagnostico_atencion_medica_atencion_id",
                        column: x => x.atencion_id,
                        principalTable: "atencion_medica",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                    table.ForeignKey(
                        name: "FK_atencion_diagnostico_cie10_cie10_id",
                        column: x => x.cie10_id,
                        principalTable: "cie10",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateTable(
                name: "receta_detalle",
                columns: table => new
                {
                    id = table.Column<int>(type: "int", nullable: false)
                        .Annotation("SqlServer:Identity", "1, 1"),
                    atencion_id = table.Column<int>(type: "int", nullable: false),
                    medicamento = table.Column<string>(type: "nvarchar(150)", maxLength: 150, nullable: false),
                    dosis = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    frecuencia = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    duracion_dias = table.Column<int>(type: "int", nullable: false),
                    indicaciones = table.Column<string>(type: "nvarchar(500)", maxLength: 500, nullable: true),
                    fecha_creacion = table.Column<DateTime>(type: "datetime2", nullable: false),
                    usuario_creacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: false),
                    fecha_actualizacion = table.Column<DateTime>(type: "datetime2", nullable: true),
                    usuario_actualizacion = table.Column<string>(type: "nvarchar(50)", maxLength: 50, nullable: true)
                },
                constraints: table =>
                {
                    table.PrimaryKey("PK_receta_detalle", x => x.id);
                    table.CheckConstraint("ck_receta_detalle_duracion", "duracion_dias BETWEEN 1 AND 365");
                    table.ForeignKey(
                        name: "FK_receta_detalle_atencion_medica_atencion_id",
                        column: x => x.atencion_id,
                        principalTable: "atencion_medica",
                        principalColumn: "id",
                        onDelete: ReferentialAction.Restrict);
                });

            migrationBuilder.CreateIndex(
                name: "IX_aseguradora_nombre",
                table: "aseguradora",
                column: "nombre",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_atencion_diagnostico_atencion_id_cie10_id",
                table: "atencion_diagnostico",
                columns: new[] { "atencion_id", "cie10_id" },
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_atencion_diagnostico_cie10_id",
                table: "atencion_diagnostico",
                column: "cie10_id");

            migrationBuilder.CreateIndex(
                name: "IX_atencion_medica_cita_id",
                table: "atencion_medica",
                column: "cita_id",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_cie10_codigo",
                table: "cie10",
                column: "codigo",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_cita_medica_codigo_cita",
                table: "cita_medica",
                column: "codigo_cita",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_cita_medica_especialidad_id",
                table: "cita_medica",
                column: "especialidad_id");

            migrationBuilder.CreateIndex(
                name: "IX_cita_medica_medico_id_fecha_hora_cita",
                table: "cita_medica",
                columns: new[] { "medico_id", "fecha_hora_cita" });

            migrationBuilder.CreateIndex(
                name: "IX_cita_medica_paciente_id",
                table: "cita_medica",
                column: "paciente_id");

            migrationBuilder.CreateIndex(
                name: "IX_especialidad_nombre",
                table: "especialidad",
                column: "nombre",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_historial_cita_cita_id",
                table: "historial_cita",
                column: "cita_id");

            migrationBuilder.CreateIndex(
                name: "IX_horario_medico_medico_id_dia_semana",
                table: "horario_medico",
                columns: new[] { "medico_id", "dia_semana" });

            migrationBuilder.CreateIndex(
                name: "IX_medico_codigo_colegiatura",
                table: "medico",
                column: "codigo_colegiatura",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_medico_persona_id",
                table: "medico",
                column: "persona_id",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_medico_especialidad_especialidad_id",
                table: "medico_especialidad",
                column: "especialidad_id");

            migrationBuilder.CreateIndex(
                name: "IX_medico_especialidad_medico_id_especialidad_id",
                table: "medico_especialidad",
                columns: new[] { "medico_id", "especialidad_id" },
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_paciente_aseguradora_id",
                table: "paciente",
                column: "aseguradora_id");

            migrationBuilder.CreateIndex(
                name: "IX_paciente_codigo_paciente",
                table: "paciente",
                column: "codigo_paciente",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_paciente_persona_id",
                table: "paciente",
                column: "persona_id",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_pago_transaccion_cita_id",
                table: "pago_transaccion",
                column: "cita_id");

            migrationBuilder.CreateIndex(
                name: "IX_pago_transaccion_codigo_transaccion",
                table: "pago_transaccion",
                column: "codigo_transaccion",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_pago_transaccion_numero_comprobante",
                table: "pago_transaccion",
                column: "numero_comprobante",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_persona_tipo_documento_numero_documento",
                table: "persona",
                columns: new[] { "tipo_documento", "numero_documento" },
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_receta_detalle_atencion_id",
                table: "receta_detalle",
                column: "atencion_id");

            migrationBuilder.CreateIndex(
                name: "IX_rol_nombre",
                table: "rol",
                column: "nombre",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_triaje_cita_id",
                table: "triaje",
                column: "cita_id",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_usuario_persona_id",
                table: "usuario",
                column: "persona_id",
                unique: true);

            migrationBuilder.CreateIndex(
                name: "IX_usuario_refresh_token_hash",
                table: "usuario",
                column: "refresh_token_hash");

            migrationBuilder.CreateIndex(
                name: "IX_usuario_rol_id",
                table: "usuario",
                column: "rol_id");

            migrationBuilder.CreateIndex(
                name: "IX_usuario_username",
                table: "usuario",
                column: "username",
                unique: true);
        }

        /// <inheritdoc />
        protected override void Down(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.DropTable(
                name: "atencion_diagnostico");

            migrationBuilder.DropTable(
                name: "historial_cita");

            migrationBuilder.DropTable(
                name: "horario_medico");

            migrationBuilder.DropTable(
                name: "medico_especialidad");

            migrationBuilder.DropTable(
                name: "pago_transaccion");

            migrationBuilder.DropTable(
                name: "receta_detalle");

            migrationBuilder.DropTable(
                name: "triaje");

            migrationBuilder.DropTable(
                name: "usuario");

            migrationBuilder.DropTable(
                name: "cie10");

            migrationBuilder.DropTable(
                name: "atencion_medica");

            migrationBuilder.DropTable(
                name: "rol");

            migrationBuilder.DropTable(
                name: "cita_medica");

            migrationBuilder.DropTable(
                name: "especialidad");

            migrationBuilder.DropTable(
                name: "medico");

            migrationBuilder.DropTable(
                name: "paciente");

            migrationBuilder.DropTable(
                name: "aseguradora");

            migrationBuilder.DropTable(
                name: "persona");
        }
    }
}
