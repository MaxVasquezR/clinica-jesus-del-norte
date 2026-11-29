using System.Reflection;
using System.Security.Claims;
using System.Text.Encodings.Web;
using System.Text.Json.Serialization;
using System.Text.Unicode;
using ClinicaJesusDelNorte.API.Components;
using ClinicaJesusDelNorte.API.Components.Services;
using ClinicaJesusDelNorte.API.Data;
using ClinicaJesusDelNorte.API.Middleware;
using ClinicaJesusDelNorte.API.Models.Entities;
using ClinicaJesusDelNorte.API.Repository;
using ClinicaJesusDelNorte.API.Seguridad;
using ClinicaJesusDelNorte.API.Services;
using Microsoft.AspNetCore.Authentication.JwtBearer;
using Microsoft.AspNetCore.Identity;
using Microsoft.EntityFrameworkCore;
using Microsoft.IdentityModel.Tokens;
using Microsoft.OpenApi.Models;

var builder = WebApplication.CreateBuilder(args);

builder.Services.AddControllers(options =>
    {
        options.ModelBindingMessageProvider.SetAttemptedValueIsInvalidAccessor(
            (valor, campo) => $"El valor '{valor}' no es válido para {campo}.");
        options.ModelBindingMessageProvider.SetNonPropertyAttemptedValueIsInvalidAccessor(
            valor => $"El valor '{valor}' no es válido.");
    })
    .ConfigureApiBehaviorOptions(options =>
    {
        options.InvalidModelStateResponseFactory = ValidationResponseFactory.Crear;
        options.SuppressMapClientErrors = true;
    })
    .AddJsonOptions(options =>
    {
        options.JsonSerializerOptions.Converters.Add(new JsonStringEnumConverter());
        options.JsonSerializerOptions.DefaultIgnoreCondition = JsonIgnoreCondition.WhenWritingNull;
        options.JsonSerializerOptions.Encoder = JavaScriptEncoder.Create(UnicodeRanges.All);
        options.AllowInputFormatterExceptionMessages = false;
    });

// Autenticación JWT: el usuario del token es el que queda en usuarioCreacion / usuarioActualizacion.
var jwt = builder.Configuration.GetSection("Jwt").Get<JwtOptions>()
    ?? throw new InvalidOperationException("Falta la sección Jwt en appsettings.json.");
builder.Services.AddSingleton(jwt);
builder.Services
    .AddAuthentication(JwtBearerDefaults.AuthenticationScheme)
    .AddJwtBearer(options =>
    {
        options.TokenValidationParameters = new TokenValidationParameters
        {
            ValidateIssuer = true,
            ValidIssuer = jwt.Emisor,
            ValidateAudience = true,
            ValidAudience = jwt.Audiencia,
            ValidateIssuerSigningKey = true,
            IssuerSigningKey = jwt.ClaveDeFirma(),
            ValidateLifetime = true,
            ClockSkew = TimeSpan.FromMinutes(1),
            NameClaimType = ClaimTypes.Name,
            RoleClaimType = ClaimTypes.Role
        };
        options.Events = new JwtBearerEvents
        {
            // Un token emitido antes de desactivar al usuario o de cambiar su rol deja de servir.
            OnTokenValidated = context =>
            {
                var servicios = context.HttpContext.RequestServices;
                var id = int.TryParse(context.Principal?.FindFirstValue(ClaimTypes.NameIdentifier), out var valor) ? valor : 0;
                var usuario = servicios.GetRequiredService<IRepositorio<Usuario>>().GetById(id);
                var rol = usuario is null ? null : servicios.GetRequiredService<IRepositorio<Rol>>().GetById(usuario.RolId);

                if (usuario is null || !usuario.Activo || rol is null || !rol.Activo ||
                    context.Principal?.IsInRole(rol.Nombre.ToString()) != true)
                {
                    context.Fail("La sesión ya no es válida. Inicie sesión nuevamente.");
                }

                return Task.CompletedTask;
            }
        };
    });
builder.Services.AddAuthorization();

builder.Services.AddEndpointsApiExplorer();
builder.Services.AddSwaggerGen(options =>
{
    options.SwaggerDoc("v1", new OpenApiInfo
    {
        Title = "Clínica Jesús del Norte — CitaSync API",
        Version = "v1",
        Description = "API RESTful para la gestión de citas médicas, pacientes, médicos y flujo clínico " +
                      "(triaje, atención y pagos). Persistencia en SQL Server con Entity Framework Core. " +
                      "Inicie sesión en POST /api/auth/login y use el botón Authorize con el token.",
        Contact = new OpenApiContact
        {
            Name = "Equipo CitaSync — Clínica Jesús del Norte",
            Email = "citasync@jesusdelnorte.pe"
        }
    });

    options.AddSecurityDefinition("Bearer", new OpenApiSecurityScheme
    {
        Name = "Authorization",
        Type = SecuritySchemeType.Http,
        Scheme = "bearer",
        BearerFormat = "JWT",
        In = ParameterLocation.Header,
        Description = "Pegue solo el token devuelto por POST /api/auth/login."
    });
    options.AddSecurityRequirement(new OpenApiSecurityRequirement
    {
        {
            new OpenApiSecurityScheme { Reference = new OpenApiReference { Type = ReferenceType.SecurityScheme, Id = "Bearer" } },
            Array.Empty<string>()
        }
    });

    var xmlFile = $"{Assembly.GetExecutingAssembly().GetName().Name}.xml";
    var xmlPath = Path.Combine(AppContext.BaseDirectory, xmlFile);
    if (File.Exists(xmlPath))
    {
        options.IncludeXmlComments(xmlPath);
    }
});

// Seguridad
builder.Services.AddHttpContextAccessor();
builder.Services.AddSingleton<IUsuarioActual, UsuarioActual>();
builder.Services.AddSingleton<ITokenService, TokenService>();
builder.Services.AddSingleton<IPasswordHasher<Usuario>, PasswordHasher<Usuario>>();

// Persistencia: SQL Server con Entity Framework Core (un DbContext por solicitud)
builder.Services.AddDbContext<ClinicaDbContext>(options =>
    options.UseSqlServer(
        builder.Configuration.GetConnectionString("Clinica")
            ?? throw new InvalidOperationException("Falta ConnectionStrings:Clinica en appsettings.json."),
        sql => sql.EnableRetryOnFailure()));
builder.Services.AddScoped(typeof(IRepositorio<>), typeof(Repositorio<>));
builder.Services.AddScoped<Secuencias>();

// Servicios de negocio
builder.Services.AddScoped<IPersonaService, PersonaService>();
builder.Services.AddScoped<IPacienteService, PacienteService>();
builder.Services.AddScoped<IMedicoService, MedicoService>();
builder.Services.AddScoped<IEspecialidadService, EspecialidadService>();
builder.Services.AddScoped<IAseguradoraService, AseguradoraService>();
builder.Services.AddScoped<ICie10Service, Cie10Service>();
builder.Services.AddScoped<IUsuarioService, UsuarioService>();
builder.Services.AddScoped<IAuthService, AuthService>();
builder.Services.AddScoped<CitaFlujo>();
builder.Services.AddScoped<ICitaService, CitaService>();
builder.Services.AddScoped<IFlujoClinicoService, FlujoClinicoService>();
builder.Services.AddScoped<IPagoService, PagoService>();
builder.Services.AddScoped<IReporteService, ReporteService>();
builder.Services.AddScoped<DatosIniciales>();

// Interfaz Blazor (Interactive Server): consume la misma API con el token del usuario
builder.Services.AddRazorComponents()
    .AddInteractiveServerComponents();
builder.Services.AddHttpClient();
builder.Services.AddScoped<SesionClinica>();
builder.Services.AddScoped<ApiCliente>();

var app = builder.Build();

// Si la base no existe la crea con docs/script-citasync.sql; si está vacía, carga los datos de demostración.
InicializadorBaseDatos.CrearSiNoExiste(
    builder.Configuration.GetConnectionString("Clinica")!,
    Path.Combine(AppContext.BaseDirectory, "Data", "script-citasync.sql"),
    app.Logger);
using (var scope = app.Services.CreateScope())
{
    scope.ServiceProvider.GetRequiredService<DatosIniciales>().Cargar();
}

app.UseMiddleware<ExceptionMiddleware>();

app.UseSwagger();
app.UseSwaggerUI(options =>
{
    options.SwaggerEndpoint("/swagger/v1/swagger.json", "CitaSync API v1");
    options.DocumentTitle = "Clínica Jesús del Norte — CitaSync";
    options.RoutePrefix = "swagger";
});

app.UseAuthentication();
app.UseAuthorization();
app.UseAntiforgery();

// Todo endpoint de la API exige sesión salvo los marcados con [AllowAnonymous] (login y refresh).
app.MapControllers().RequireAuthorization();
// css, imágenes y _framework/blazor.web.js (activos estáticos de .NET 9)
app.MapStaticAssets();
// Las pantallas no exigen token: cada llamada que hacen a la API lleva el JWT y la API decide por rol.
app.MapRazorComponents<App>()
    .AddInteractiveServerRenderMode();

app.Run();
