using System.Security.Cryptography;
using System.Text;

namespace ClinicaJesusDelNorte.API.Seguridad;

public static class RefreshTokenFactory
{
    public static string Crear() => Convert.ToBase64String(RandomNumberGenerator.GetBytes(32));

    public static string Hash(string token) =>
        Convert.ToBase64String(SHA256.HashData(Encoding.UTF8.GetBytes(token)));
}
