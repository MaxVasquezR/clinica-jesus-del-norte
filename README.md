# Clínica Jesús del Norte - CitaSync

Sistema de citas médicas para la Clínica Jesús del Norte. Es una API REST en ASP.NET Core con base de datos en SQL Server, seguridad con JWT por roles y una aplicación web en Blazor para el personal de la clínica.

Proyecto final del curso Desarrollo de Servicios Web (IDAT, 2026).

## Integrantes

- Max Ayrton Vásquez Ruiz
- Luz Gabriela Cochachin Camacllanqui
- Brayan Luis Carpio Alegre
- Alexander Navas Rivadeneyra
- Danny Daniela Relaiza Bances

Docente: Ing. Daniel Arias Huallullo

Repositorio: https://github.com/MaxVasquezR/clinica-jesus-del-norte

## Contenido

1. [Descripción](#descripción)
2. [Tecnologías](#tecnologías)
3. [Instalación y ejecución](#instalación-y-ejecución)
4. [Usuarios de prueba](#usuarios-de-prueba)
5. [Modelo de datos](#modelo-de-datos)
6. [Flujo de la cita](#flujo-de-la-cita)
7. [Seguridad](#seguridad)
8. [Endpoints](#endpoints)
9. [Pruebas con Postman](#pruebas-con-postman)
10. [Capturas](#capturas)
11. [Estructura del proyecto](#estructura-del-proyecto)
12. [Problemas frecuentes](#problemas-frecuentes)

## Descripción

La clínica llevaba sus citas en agendas y hojas de cálculo. Eso causaba citas cruzadas con el mismo médico, pacientes duplicados y ningún registro de quién reservó, atendió o cobró.

CitaSync cubre el recorrido completo del paciente:

```text
Recepción  ->  Enfermería  ->  Médico                 ->  Caja
reserva,       triaje          atención, diagnóstico      pago con boleta
confirma y                     CIE-10 y receta            o factura
registra la llegada
```

- Cada registro guarda quién lo creó y quién lo modificó (auditoría en las 17 tablas).
- El modelo de datos se diseñó en JHipster JDL ([`docs/citasync.jdl`](docs/citasync.jdl)).
- Solo el personal usa el sistema; el paciente no inicia sesión.
- La interfaz Blazor no accede a la base de datos: usa la misma API con el token del usuario, así las reglas y los permisos son iguales para la interfaz y para Postman.

## Tecnologías

| Tecnología | Uso |
|------------|-----|
| ASP.NET Core (.NET 9 o 10) | API REST e interfaz Blazor Interactive Server |
| Entity Framework Core 9 | Scaffold-DbContext, repositorios, consultas LINQ y procedimiento almacenado |
| SQL Server 2019 o superior | Base de datos `CitaSyncClinica` |
| JWT Bearer | Autenticación sin estado con refresh token |
| Swagger | Documentación interactiva en `/swagger` |
| Postman / Newman | 94 pruebas funcionales |

El proyecto compila para .NET 10 si está instalado el SDK 10, y para .NET 9 con el SDK 9.

## Instalación y ejecución

Requisitos: .NET SDK 9 o 10 y SQL Server (Developer, Express o LocalDB).

```bash
git clone https://github.com/MaxVasquezR/clinica-jesus-del-norte.git
cd clinica-jesus-del-norte
dotnet restore
dotnet tool restore
dotnet run --project src/ClinicaJesusDelNorte.API
```

En Visual Studio basta con abrir `ClinicaJesusDelNorte.slnx` y ejecutar el perfil `http`.

Al arrancar, si la base `CitaSyncClinica` no existe, la API la crea con `docs/script-citasync.sql` y carga los datos de prueba. Luego queda disponible en:

| Recurso | URL |
|---------|-----|
| Interfaz Blazor | http://localhost:8080 |
| Swagger | http://localhost:8080/swagger |

### Conexión a SQL Server

La cadena está en `src/ClinicaJesusDelNorte.API/appsettings.json`:

```json
"ConnectionStrings": {
  "Clinica": "Server=localhost;Database=CitaSyncClinica;Trusted_Connection=True;TrustServerCertificate=True"
}
```

| Instalación | Valor de `Server` |
|-------------|-------------------|
| Instancia predeterminada | `localhost` |
| SQL Server Express | `localhost\SQLEXPRESS` |
| LocalDB | `(localdb)\MSSQLLocalDB` |

Con usuario SQL, reemplazar `Trusted_Connection=True` por `User Id=...;Password=...`.

### Base de datos y Scaffold-DbContext

El proyecto trabaja en el orden que pide la rúbrica: primero la base, después el mapeo con `Scaffold-DbContext` y encima los repositorios con Entity Framework Core.

```text
docs/citasync.jdl  ->  docs/script-citasync.sql  ->  Scaffold-DbContext  ->  Repositorio<T> y servicios
 (diseño JHipster)      (crea la base en SQL Server)   (genera entidades      (usan las entidades
                                                        y ClinicaDbContext)     generadas)
```

1. Crear la base con [`docs/script-citasync.sql`](docs/script-citasync.sql): 17 tablas con sus claves, índices, restricciones `CHECK` y el procedimiento almacenado. Se ejecuta en SSMS (F5) o con:

   ```powershell
   sqlcmd -S localhost -E -C -i docs/script-citasync.sql
   ```

   Si la base no existe cuando arranca la API, la API ejecuta este mismo script sola, así que también basta con F5 en Visual Studio.

2. Mapear las entidades con `Scaffold-DbContext`. Desde la Consola del Administrador de paquetes de Visual Studio:

   ```powershell
   Scaffold-DbContext "Server=localhost;Database=CitaSyncClinica;Trusted_Connection=True;TrustServerCertificate=True" Microsoft.EntityFrameworkCore.SqlServer -OutputDir Models/Entities -Namespace ClinicaJesusDelNorte.API.Models.Entities -ContextDir Data -Context ClinicaDbContext -ContextNamespace ClinicaJesusDelNorte.API.Data -NoOnConfiguring -NoPluralize -Force
   ```

   O desde la terminal:

   ```bash
   dotnet tool restore
   dotnet tool run dotnet-ef dbcontext scaffold "Server=localhost;Database=CitaSyncClinica;Trusted_Connection=True;TrustServerCertificate=True" Microsoft.EntityFrameworkCore.SqlServer --project src/ClinicaJesusDelNorte.API --output-dir Models/Entities --namespace ClinicaJesusDelNorte.API.Models.Entities --context-dir Data --context ClinicaDbContext --context-namespace ClinicaJesusDelNorte.API.Data --no-onconfiguring --no-pluralize --force
   ```

   El scaffold genera las 17 clases de `Models/Entities` y `Data/ClinicaDbContext.cs`, que son las que usa la API. La plantilla `CodeTemplates/EFCore/EntityType.t4` hace que cada entidad herede de `EntidadAuditable` y que columnas como `estado` salgan como enum de C#.

3. Lo que el scaffold no genera está en archivos `partial`, para que un nuevo scaffold no lo borre:
   - `Data/ClinicaDbContext.Partial.cs`: llena la auditoría con el usuario del token y convierte los enums (`EnTriaje` en C#, `'EN_TRIAJE'` en la base).
   - `Models/Entities/Partials/Persona.cs`: el nombre completo.

Para cambiar el modelo: se edita el JDL y el script, se recrea la base y se vuelve a ejecutar el scaffold.

Para empezar de cero (por ejemplo, antes de correr Postman otra vez):

```powershell
sqlcmd -S localhost -E -C -Q "ALTER DATABASE CitaSyncClinica SET SINGLE_USER WITH ROLLBACK IMMEDIATE; DROP DATABASE CitaSyncClinica;"
```

Al volver a ejecutar la API, la base se crea con el script y se cargan los datos de prueba.

## Usuarios de prueba

Contraseña de todos: `CitaSync2026`

| Usuario | Rol | Qué hace |
|---------|-----|----------|
| `admin` | Administrador | Usuarios, médicos, horarios, catálogos y reportes |
| `recepcion` | Recepcionista | Pacientes y citas: reservar, confirmar, registrar llegada, cancelar |
| `enfermeria` | Enfermera | Triaje |
| `cmendoza` | Médico (Cardiología) | Atención, diagnósticos y receta de sus citas |
| `jsalazar` | Médico (Pediatría) | Atención, diagnósticos y receta de sus citas |
| `caja` | Cajero | Pagos, anulaciones y reembolsos |

La base también trae 3 especialidades, 3 médicos con horario, 3 aseguradoras, 8 códigos CIE-10, 2 pacientes y una cita confirmada (`CJN-2026-0001`).

## Modelo de datos

El modelo está en [`docs/citasync.jdl`](docs/citasync.jdl): 17 entidades y 10 enumeraciones. Para ver el diagrama de JHipster, pegar el archivo en [JDL-Studio](https://start.jhipster.tech/jdl-studio/). El diagrama con todas las columnas está en [`docs/diagrama-entidad-relacion.png`](docs/diagrama-entidad-relacion.png).

```mermaid
erDiagram
    PERSONA ||--o| USUARIO : "tiene cuenta"
    ROL ||--o{ USUARIO : "asigna"
    PERSONA ||--o| PACIENTE : "es"
    PERSONA ||--o| MEDICO : "es"
    ASEGURADORA |o--o{ PACIENTE : "asegura"
    MEDICO ||--o{ MEDICO_ESPECIALIDAD : "atiende"
    ESPECIALIDAD ||--o{ MEDICO_ESPECIALIDAD : "tiene"
    MEDICO ||--o{ HORARIO_MEDICO : "trabaja en"
    PACIENTE ||--o{ CITA_MEDICA : "reserva"
    MEDICO ||--o{ CITA_MEDICA : "atiende"
    ESPECIALIDAD ||--o{ CITA_MEDICA : "clasifica"
    CITA_MEDICA ||--o{ HISTORIAL_CITA : "registra"
    CITA_MEDICA ||--o| TRIAJE : "tiene"
    CITA_MEDICA ||--o| ATENCION_MEDICA : "tiene"
    CITA_MEDICA ||--o{ PAGO_TRANSACCION : "cobra"
    ATENCION_MEDICA ||--o{ ATENCION_DIAGNOSTICO : "diagnostica"
    CIE10 ||--o{ ATENCION_DIAGNOSTICO : "clasifica"
    ATENCION_MEDICA ||--o{ RECETA_DETALLE : "receta"
```

| Grupo | Tablas |
|-------|--------|
| Seguridad | `rol`, `usuario` |
| Personas y catálogos | `persona`, `paciente`, `medico`, `especialidad`, `medico_especialidad`, `horario_medico`, `aseguradora`, `cie10` |
| Citas | `cita_medica`, `historial_cita` |
| Atención clínica | `triaje`, `atencion_medica`, `atencion_diagnostico`, `receta_detalle` |
| Pagos | `pago_transaccion` |

Puntos importantes del modelo:

- La base sigue las convenciones de JHipster: tablas y columnas en `snake_case`, claves foráneas `<relacion>_id` y enums guardados en mayúsculas (`EN_TRIAJE`).
- Todas las tablas tienen `fecha_creacion`, `usuario_creacion`, `fecha_actualizacion` y `usuario_actualizacion`. Las llena `ClinicaDbContext` al guardar, con el usuario del token (`SISTEMA` en los datos iniciales).
- Las relaciones muchos a muchos (`medico_especialidad`, `atencion_diagnostico`) son tablas propias para que también tengan auditoría.
- Paciente, médico y usuario comparten la tabla `persona`; una persona se registra una sola vez por documento.
- No se borra nada físicamente: las bajas ponen `activo = 0`.
- Hay índices únicos en documento, colegiatura, códigos y nombres, y restricciones `CHECK` en montos, precios y duraciones.
- El procedimiento almacenado `dbo.sp_resumen_citas_por_medico` resume las citas y lo recaudado por médico en un rango de fechas.

## Flujo de la cita

```mermaid
stateDiagram-v2
    [*] --> Solicitada: Recepción reserva
    Solicitada --> Confirmada: Recepción confirma
    Confirmada --> EnTriaje: Enfermería registra triaje
    Confirmada --> NoAsistio: Recepción
    EnTriaje --> EnAtencion: Médico inicia atención
    EnAtencion --> Finalizada: Médico completa
    Solicitada --> Cancelada
    Confirmada --> Cancelada
    EnTriaje --> Cancelada
    EnAtencion --> Cancelada
    Finalizada --> [*]
    Cancelada --> [*]
    NoAsistio --> [*]
```

Cada cambio de estado queda en `historial_cita` con el usuario que lo hizo. Las reglas principales son:

- La cita debe caer dentro del horario del médico y no cruzarse con otra cita suya (409 si hay cruce).
- El médico tiene que atender la especialidad elegida.
- El precio se congela al reservar: si luego cambia la tarifa, la cita conserva su precio.
- El triaje solo se registra cuando el paciente ya llegó.
- Solo el médico asignado puede atender la cita, y para completarla necesita un diagnóstico principal.
- Una cita solo puede tener un pago vigente. Para anular o reembolsar hay que dar el motivo.
- Los estados `EnTriaje`, `EnAtencion` y `Finalizada` no se pueden poner a mano (422).

## Seguridad

- `POST /api/auth/login` devuelve un access token (30 minutos) y un refresh token (7 días).
- `POST /api/auth/refresh` entrega un par nuevo. El refresh token usado deja de servir y en la base solo se guarda su hash.
- El token se envía en la cabecera `Authorization: Bearer {token}`. En Swagger se usa el botón Authorize.
- El filtro propio `FiltroRol` responde 401 sin sesión y 403 si el rol no alcanza, indicando qué rol puede hacerlo.
- Un token deja de servir si el usuario se desactiva o cambia de rol.
- Tres contraseñas incorrectas bloquean la cuenta 15 minutos.
- Las contraseñas se guardan con hash (`PasswordHasher` de ASP.NET Core).

Permisos por módulo:

| Módulo | Consultar | Registrar o modificar |
|--------|-----------|-----------------------|
| Usuarios y roles | Administrador | Administrador |
| Pacientes | Todos | Recepcionista |
| Médicos y horarios | Todos | Administrador |
| Especialidades, aseguradoras y CIE-10 | Todos | Administrador |
| Citas e historial | Todos | Recepcionista |
| Triaje | Todos | Enfermera |
| Atención, diagnósticos y receta | Enfermera, Médico | Médico asignado a la cita |
| Pagos | Administrador, Recepcionista, Cajero | Cajero |
| Reportes | Administrador | - |

## Endpoints

Todas las rutas, salvo login y refresh, necesitan token. Los listados se paginan con `?page=0&size=20`.

| Recurso | Rutas |
|---------|-------|
| Autenticación | `POST /api/auth/login`, `POST /api/auth/refresh`, `GET /api/auth/perfil` |
| Usuarios | `GET /api/roles`, `GET POST /api/usuarios`, `GET PUT /api/usuarios/{id}`, `PATCH /api/usuarios/{id}/desbloquear`, `PATCH /api/usuarios/{id}/contrasena` |
| Pacientes | `GET POST /api/pacientes`, `GET PUT DELETE /api/pacientes/{id}` |
| Médicos | `GET POST /api/medicos` (filtro `?especialidadId=`), `GET PUT DELETE /api/medicos/{id}` |
| Horarios | `GET POST /api/medicos/{id}/horarios`, `PUT DELETE /api/medicos/{id}/horarios/{horarioId}` |
| Especialidades | `GET POST /api/especialidades`, `GET PUT DELETE /api/especialidades/{id}` |
| Aseguradoras | `GET POST /api/aseguradoras`, `GET PUT DELETE /api/aseguradoras/{id}` |
| CIE-10 | `GET POST /api/cie10` (búsqueda `?buscar=`), `GET PUT DELETE /api/cie10/{id}` |
| Citas | `GET POST /api/citas` (filtros `estado`, `medicoId`, `pacienteId`), `GET PUT DELETE /api/citas/{id}`, `PATCH /api/citas/{id}/estado`, `PATCH /api/citas/{id}/llegada`, `GET /api/citas/{id}/historial` |
| Triaje | `GET POST /api/citas/{id}/triaje` |
| Atención | `GET POST PUT /api/citas/{id}/atencion`, `POST /api/citas/{id}/atencion/diagnosticos`, `PATCH /api/citas/{id}/atencion/diagnosticos/{diagnosticoId}/principal`, `POST /api/citas/{id}/atencion/receta` |
| Pagos | `GET POST /api/citas/{id}/pagos`, `PATCH /api/citas/{id}/pagos/{pagoId}/estado` |
| Reportes | `GET /api/reportes/citas-por-medico?desde=2026-11-01&hasta=2026-11-30` |

En los `DELETE` se hace una baja lógica, salvo en citas, donde el `DELETE` cancela la cita.

Todas las respuestas tienen el mismo formato:

```json
{ "success": true, "message": "Paciente registrado correctamente.", "data": { } }
```

```json
{ "success": false, "message": "Error de validación de datos de entrada.", "errors": ["El campo Apellidos es obligatorio."] }
```

| Código | Cuándo |
|--------|--------|
| 200 / 201 | Operación correcta / registro creado |
| 400 | Datos inválidos (con la lista `errors`) |
| 401 | Sin token, token vencido o credenciales incorrectas |
| 403 | El rol no tiene permiso |
| 404 | El registro no existe |
| 409 | Duplicado o cruce de horario |
| 422 | Se incumple una regla de negocio |

### Ejemplos de uso

Respuestas reales de la API (recortadas donde dice `...`).

Iniciar sesión, `POST /api/auth/login`:

```json
{ "username": "recepcion", "contrasena": "CitaSync2026" }
```

```json
{
  "success": true,
  "message": "Sesión iniciada correctamente.",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "tipoToken": "Bearer",
    "refreshToken": "vs6WnnyoAwpQjYcLrRdfBVZ2UlbWnigc/VtyIYxuIP4=",
    "expira": "2026-11-28T22:03:23Z",
    "usuario": { "id": 2, "username": "recepcion", "rol": "Recepcionista", "persona": { "nombreCompleto": "María Torres Vega", "...": "..." } }
  }
}
```

Registrar un paciente, `POST /api/pacientes` (rol Recepcionista). La respuesta trae el código de historia clínica y la auditoría con el usuario del token:

```json
{
  "persona": { "tipoDocumento": "DNI", "numeroDocumento": "40000005", "nombres": "Ana Lucía", "apellidos": "Quispe Ramos", "sexo": "Femenino" },
  "aseguradoraId": 1,
  "numeroPoliza": "RIM-2026-001",
  "alergias": "Penicilina"
}
```

```json
{
  "success": true,
  "message": "Paciente registrado correctamente.",
  "data": {
    "id": 3,
    "codigoPaciente": "PAC-2026-0003",
    "aseguradoraNombre": "Rímac Seguros",
    "numeroPoliza": "RIM-2026-001",
    "activo": true,
    "persona": { "nombreCompleto": "Ana Lucía Quispe Ramos", "...": "..." },
    "fechaCreacion": "2026-11-28T21:33:23Z",
    "usuarioCreacion": "recepcion"
  }
}
```

Reservar una cita, `POST /api/citas` (rol Recepcionista). La fecha debe caer en el horario del médico:

```json
{ "pacienteId": 1, "medicoId": 1, "especialidadId": 1, "fechaHoraCita": "2026-12-01T09:00:00", "motivoConsulta": "Control de presión arterial" }
```

Errores frecuentes:

```json
// 403: Recepción intenta registrar una especialidad
{ "success": false, "message": "Su rol no tiene permiso para esta operación. Roles permitidos: Administrador." }

// 409: el médico ya tiene una cita a esa hora
{ "success": false, "message": "El médico ya tiene la cita CJN-2026-0002 a las 11:00 (posible overbooking)." }

// 422: se intenta poner a mano un estado del flujo clínico
{ "success": false, "message": "El estado Finalizada no se asigna a mano. Se asigna cuando el médico completa la atención." }
```

Ejemplo completo con cURL:

```bash
TOKEN=$(curl -s -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"recepcion","contrasena":"CitaSync2026"}' | jq -r .data.token)

curl -X POST http://localhost:8080/api/pacientes \
  -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" \
  -d '{"persona":{"tipoDocumento":"DNI","numeroDocumento":"40000005","nombres":"Ana Lucía","apellidos":"Quispe Ramos"}}'

curl http://localhost:8080/api/citas/1/historial -H "Authorization: Bearer $TOKEN"
```

El archivo [`ClinicaJesusDelNorte.API.http`](src/ClinicaJesusDelNorte.API/ClinicaJesusDelNorte.API.http) tiene más ejemplos para Visual Studio.

## Pruebas con Postman

1. Iniciar la API con la base recién creada.
2. Importar [`postman/CitaSync_API_Tests.json`](postman/CitaSync_API_Tests.json).
3. Ejecutar la colección completa con el Runner, en orden. La carpeta 01 inicia sesión con cada rol y guarda los tokens.

También se puede correr desde consola con `npx newman run postman/CitaSync_API_Tests.json`.

Cada solicitud sigue el formato `NN.MM [POSITIVA|NEGATIVA] Acción → código esperado` y trae en su descripción el objetivo, el rol y el resultado esperado.

| Carpeta | Positivas | Negativas |
|---------|:---------:|:---------:|
| 01 · Autenticación y sesión | 8 | 5 |
| 02 · Pacientes | 4 | 6 |
| 03 · Citas | 6 | 8 |
| 04 · Triaje | 1 | 3 |
| 05 · Atención médica | 9 | 4 |
| 06 · Pagos | 4 | 5 |
| 07 · Usuarios y roles | 5 | 4 |
| 08 · Catálogos, médicos y horarios | 10 | 9 |
| 09 · Reportes | 1 | 2 |
| Total | 48 | 46 |

Resultado contra SQL Server: 94 solicitudes y 547 aserciones, sin fallos.

## Capturas

Citas vistas por Recepción: agenda, triaje, pago e historial con el usuario de cada paso.

![Citas](docs/capturas/04-citas-recepcion.png)

Atención médica con diagnóstico CIE-10 y receta.

![Atención médica](docs/capturas/05-atencion-medico.png)

Swagger con el botón Authorize.

![Swagger](docs/capturas/07-swagger.png)

Más capturas en [`docs/capturas`](docs/capturas).

## Estructura del proyecto

```text
docs/                       Modelo JDL, script SQL, diagrama y capturas
postman/                    Colección de pruebas
src/ClinicaJesusDelNorte.API/
├── Components/             Interfaz Blazor (páginas, layout, cliente de la API)
├── Controllers/            Endpoints REST
├── CodeTemplates/EFCore/   Plantilla que usa Scaffold-DbContext para generar las entidades
├── Data/                   ClinicaDbContext (generado por scaffold), su partial y el inicializador de la base
├── Middleware/             Manejo centralizado de errores
├── Models/                 Entidades (generadas por scaffold), DTOs, enums y respuestas comunes
├── Repository/             Repositorio genérico con EF Core
├── Seguridad/              JWT, refresh token, FiltroRol y usuario de la sesión
├── Services/               Reglas de negocio y datos iniciales
└── Program.cs              Configuración de la aplicación
```

## Problemas frecuentes

| Problema | Solución |
|----------|----------|
| No conecta a SQL Server | Revisar que el servicio esté iniciado y el nombre de la instancia en la cadena de conexión |
| `Login failed for user` | Dar acceso al usuario de Windows en SSMS o usar usuario y contraseña SQL |
| El puerto 8080 está ocupado | La API ya está corriendo; cerrarla o usar `--urls http://localhost:5050` |
| `dotnet-ef` no se reconoce | Ejecutar `dotnet tool restore` |
| Postman da 409 al repetir la colección | Borrar la base y volver a iniciar la API |
| La cita demo dice "fecha debe ser futura" | La base se creó hace días; borrarla o reservar una cita nueva |
