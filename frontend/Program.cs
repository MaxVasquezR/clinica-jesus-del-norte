using ClinicaJesusDelNorte.Web.Components;
using ClinicaJesusDelNorte.Web.Components.Services;

var builder = WebApplication.CreateBuilder(args);

// La interfaz no tiene base de datos: todo lo lee y lo guarda en el backend JHipster (carpeta backend).
var urlJHipster = builder.Configuration["JHipster:Url"]
    ?? throw new InvalidOperationException("Falta JHipster:Url en appsettings.json.");
builder.Services.AddHttpClient(ApiCliente.NombreCliente, cliente =>
{
    cliente.BaseAddress = new Uri(urlJHipster);
    // Si JHipster no responde, la pantalla avisa en segundos en vez de quedarse esperando.
    cliente.Timeout = TimeSpan.FromSeconds(20);
});

// Interfaz Blazor (Interactive Server): cada llamada a JHipster lleva el JWT del usuario.
builder.Services.AddRazorComponents()
    .AddInteractiveServerComponents();
builder.Services.AddScoped<SesionClinica>();
builder.Services.AddScoped<ApiCliente>();

var app = builder.Build();

app.UseAntiforgery();

// css, imágenes y _framework/blazor.web.js (activos estáticos de .NET 9)
app.MapStaticAssets();
// Las pantallas no exigen token: cada llamada que hacen a JHipster lleva el JWT y JHipster decide por rol.
app.MapRazorComponents<App>()
    .AddInteractiveServerRenderMode();

app.Run();
