using Microsoft.EntityFrameworkCore.Migrations;

#nullable disable

namespace ClinicaJesusDelNorte.API.Data.Migrations
{
    /// <summary>
    /// Procedimiento almacenado del reporte GET /api/reportes/citas-por-medico.
    /// Cuenta las citas de cada médico en el rango [@desde, @hasta) y suma sus pagos vigentes.
    /// Va dentro de EXEC porque CREATE PROCEDURE debe iniciar su lote, también en el script idempotente.
    /// </summary>
    public partial class ProcedimientoResumenCitas : Migration
    {
        protected override void Up(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.Sql("""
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
                """);
        }

        protected override void Down(MigrationBuilder migrationBuilder)
        {
            migrationBuilder.Sql("DROP PROCEDURE IF EXISTS dbo.sp_resumen_citas_por_medico;");
        }
    }
}
