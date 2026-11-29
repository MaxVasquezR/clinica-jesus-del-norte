using System.Text.RegularExpressions;
using Microsoft.Data.SqlClient;

namespace ClinicaJesusDelNorte.API.Data;

/// <summary>
/// Si la base no existe, ejecuta docs/script-citasync.sql, el mismo script que se corre en SSMS.
/// Así el proyecto arranca con F5 aunque nadie haya creado la base antes.
/// </summary>
public static class InicializadorBaseDatos
{
    private const string NombreEnScript = "CitaSyncClinica";

    public static void CrearSiNoExiste(string cadenaConexion, string rutaScript, ILogger logger)
    {
        var datos = new SqlConnectionStringBuilder(cadenaConexion);
        var nombreBase = datos.InitialCatalog;
        datos.InitialCatalog = "master";

        using var conexion = new SqlConnection(datos.ConnectionString);
        conexion.Open();

        using (var existe = new SqlCommand("SELECT DB_ID(@nombre)", conexion))
        {
            existe.Parameters.AddWithValue("@nombre", nombreBase);
            if (existe.ExecuteScalar() is not DBNull)
            {
                return;
            }
        }

        logger.LogInformation("La base {Base} no existe: se crea con {Script}.", nombreBase, Path.GetFileName(rutaScript));

        // Permite usar otro nombre de base en la cadena de conexión (por ejemplo, para pruebas).
        var script = File.ReadAllText(rutaScript).Replace(NombreEnScript, nombreBase);
        foreach (var lote in Regex.Split(script, @"^\s*GO\s*$", RegexOptions.Multiline | RegexOptions.IgnoreCase))
        {
            if (string.IsNullOrWhiteSpace(lote))
            {
                continue;
            }

            using var comando = new SqlCommand(lote, conexion);
            comando.ExecuteNonQuery();
        }
    }
}
