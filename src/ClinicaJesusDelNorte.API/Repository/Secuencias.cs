using ClinicaJesusDelNorte.API.Data;
using ClinicaJesusDelNorte.API.Models.Enums;

namespace ClinicaJesusDelNorte.API.Repository;

/// <summary>
/// Correlativos de los códigos de negocio (CJN-, PAC-, TXN-, B001-, F001-), calculados desde la base.
/// Ningún registro se borra físicamente, así que el conteo + 1 no repite códigos;
/// si dos solicitudes chocan, el índice único responde 409.
/// </summary>
public class Secuencias
{
    private readonly ClinicaDbContext _db;

    public Secuencias(ClinicaDbContext db)
    {
        _db = db;
    }

    public int Siguiente(string clave) => clave switch
    {
        "paciente" => _db.Paciente.Count(),
        "cita" => _db.CitaMedica.Count(),
        "pago" => _db.PagoTransaccion.Count(),
        "factura" => _db.PagoTransaccion.Count(p => p.TipoComprobante == TipoComprobante.Factura),
        "boleta" => _db.PagoTransaccion.Count(p => p.TipoComprobante == TipoComprobante.Boleta),
        _ => throw new ArgumentOutOfRangeException(nameof(clave), clave, "Secuencia desconocida.")
    } + 1;
}
