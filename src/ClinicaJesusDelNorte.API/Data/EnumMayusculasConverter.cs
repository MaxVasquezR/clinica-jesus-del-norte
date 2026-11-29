using System.Text.RegularExpressions;
using Microsoft.EntityFrameworkCore.Storage.ValueConversion;

namespace ClinicaJesusDelNorte.API.Data;

/// <summary>
/// Guarda el enum como en el JDL de JHipster: EnTriaje se escribe EN_TRIAJE y se lee de vuelta.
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
