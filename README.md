# Clínica Jesús del Norte - CitaSync

Sistema de citas médicas para la Clínica Jesús del Norte. Proyecto final del curso Desarrollo de Servicios Web (IDAT, 2026).

- **Backend:** **Java con Spring Boot y JHipster**, mediante una **API REST** con seguridad JWT por roles. JHipster genera el proyecto desde el modelo JDL, guarda los datos en su base **H2** y con **Liquibase** crea las tablas y carga los datos de ejemplo.
- **Interfaz web de JHipster:** la interfaz Angular que genera JHipster, servida por el mismo backend: página de inicio, CRUD de las 17 entidades y menú de administración (incluida la consola H2).
- **Frontend:** **Blazor con C#, HTML y CSS**, para el trabajo diario del personal de la clínica. Consume la API REST de JHipster y no tiene base de datos propia.

| Componente | Tecnologías | Carpeta | Dirección |
|------------|-------------|---------|-----------|
| Backend (API REST) | Java 21, Spring Boot y JHipster; JWT | `backend` | http://localhost:9999/api |
| Interfaz web de JHipster | Angular generado por JHipster | `backend/src/main/webapp` | http://localhost:9999 |
| Base de datos | H2 (dentro de JHipster), creada con Liquibase | `backend/h2db` | http://localhost:9999/h2-console |
| Frontend | Blazor con C#, HTML y CSS | `frontend` | http://localhost:5080 |

## Integrantes

- Max Ayrton Vásquez Ruiz
- Luz Gabriela Cochachin Camacllanqui
- Brayan Luis Carpio Alegre
- Alexander Navas Rivadeneyra
- Danny Daniela Relaiza Bances

Docente: Luis Eduardo Namuche Maldonado

Repositorio: https://github.com/MaxVasquezR/clinica-jesus-del-norte

## Contenido

**Usar el sistema**

1. [Descripción](#descripción)
2. [Requisitos](#requisitos)
3. [Cómo levantar el proyecto](#cómo-levantar-el-proyecto)
4. [Direcciones del sistema](#direcciones-del-sistema)
5. [Usuarios y contraseñas](#usuarios-y-contraseñas)
6. [Recorrido por las interfaces](#recorrido-por-las-interfaces)
7. [Datos de prueba](#datos-de-prueba)
8. [Escenarios para probar](#escenarios-para-probar)

**Cómo está hecho**

9. [Arquitectura](#arquitectura)
10. [Modelo de datos](#modelo-de-datos)
11. [Flujo de la cita y reglas](#flujo-de-la-cita-y-reglas)
12. [Seguridad](#seguridad)
13. [Endpoints](#endpoints)

**Calidad y referencia**

14. [Pruebas](#pruebas)
15. [Capturas](#capturas)
16. [Estructura del proyecto](#estructura-del-proyecto)
17. [Problemas frecuentes](#problemas-frecuentes)

---

## Descripción

### El negocio

La clínica llevaba sus citas en agendas y hojas de cálculo: había citas cruzadas con el mismo médico, pacientes duplicados y ningún registro de quién reservó, atendió o cobró. CitaSync cubre el recorrido completo del paciente:

```text
1. Recepción      registra al paciente, reserva la cita, la confirma y marca la llegada
2. Enfermería     registra el triaje (signos vitales y prioridad)
3. Médico         atiende: evolución, diagnósticos CIE-10 y receta; completa la atención
4. Caja           cobra con boleta o factura; puede anular o reembolsar
5. Administración gestiona médicos, horarios, catálogos, usuarios y reportes
```

Cada registro guarda quién lo creó y quién lo modificó (auditoría en las 17 tablas). Solo el personal usa el sistema; el paciente no inicia sesión.

### Cómo se construyó

```text
backend/citasync.jdl ──(jhipster jdl)──► Backend JHipster ──(Liquibase)──► Base H2 con 17 tablas y datos de ejemplo
                                           │
                                           ├── API REST + JWT ◄──(HTTP)── Interfaz Blazor (personal de la clínica)
                                           └── Interfaz web de JHipster (Angular, http://localhost:9999)
```

1. El modelo de datos (17 entidades, 10 enumeraciones y la configuración de la aplicación) está en [`backend/citasync.jdl`](backend/citasync.jdl).
2. JHipster genera desde ese archivo el backend completo: entidades JPA, repositorios, servicios, la API CRUD, los changelogs de Liquibase y la interfaz web en Angular (`clientFramework angular`).
3. Sobre lo generado se agregaron las reglas de la clínica (horarios, flujo de la cita, pagos), el inicio de sesión con las tablas `usuario` y `rol`, y la API que usa Blazor.
4. Al arrancar JHipster por primera vez, Liquibase crea la base H2 y carga los datos de ejemplo de la clínica.
5. Blazor muestra las pantallas de la clínica y hace todas sus lecturas y escrituras en la API de JHipster.

## Requisitos

| Programa | Versión | Para qué | Cómo comprobarlo |
|----------|---------|----------|------------------|
| Java JDK | 21 | Ejecutar el backend JHipster | `java -version` |
| .NET SDK | 9 o 10 | Ejecutar la interfaz Blazor | `dotnet --version` |
| Node.js (opcional) | 20 o superior | Correr las pruebas de Postman con Newman | `node --version` |
| Conexión a internet | Solo la primera vez | Maven descarga las dependencias, Node y los paquetes de la interfaz de JHipster | - |

No hace falta instalar ninguna base de datos: H2 viene dentro de JHipster. Maven tampoco: el proyecto trae `mvnw`, que lo descarga solo. Node para compilar la interfaz de JHipster lo descarga Maven dentro de `backend/target`.

Para instalar el JDK 21:

| Sistema | Comando |
|---------|---------|
| Windows | `winget install EclipseAdoptium.Temurin.21.JDK` (o descargarlo de https://adoptium.net) |
| Ubuntu / WSL | `sudo apt install openjdk-21-jdk` |
| macOS | `brew install openjdk@21` |

Después de instalarlo hay que abrir una terminal nueva.

## Cómo levantar el proyecto

Se levantan dos programas, cada uno en su propia terminal y en este orden: **primero JHipster (backend), después Blazor (frontend)**.

**Antes de copiar, fíjese en qué terminal está**, porque los comandos de una no funcionan en la otra:

| Si el prompt se ve así | Está en | Use la sección |
|------------------------|---------|----------------|
| `PS C:\Users\nombre>` | PowerShell de Windows | [En Windows (PowerShell)](#en-windows-powershell) |
| `usuario@PC:~$` | bash (Linux, macOS o **WSL**) | [En Linux, macOS o WSL (bash)](#en-linux-macos-o-wsl-bash) |

En bash, `.\mvnw.cmd` falla ("command not found"): ahí se escribe `./mvnw`. Java debe estar instalado en el mismo sistema donde se ejecuta JHipster: si el JDK 21 está en WSL y no en Windows, use la sección de Linux dentro de WSL.

### En Windows (PowerShell)

**Paso 1. Comprobar los requisitos**

```powershell
java -version        # debe decir 21
dotnet --version     # debe decir 9.x o 10.x
```

**Paso 2. Clonar el repositorio** (solo la primera vez)

```powershell
git clone https://github.com/MaxVasquezR/clinica-jesus-del-norte.git
cd clinica-jesus-del-norte
```

**Paso 3. Levantar el backend** (terminal 1, se deja abierta)

```powershell
cd backend
.\mvnw.cmd
```

**Paso 4. Levantar el frontend** (terminal 2: abrir otra ventana de PowerShell)

```powershell
cd clinica-jesus-del-norte\frontend
dotnet run
```

También se puede abrir `frontend/ClinicaJesusDelNorte.slnx` en Visual Studio y ejecutar el perfil `http`.

### En Linux, macOS o WSL (bash)

**Paso 1. Comprobar los requisitos**

```bash
java -version        # debe decir 21
dotnet --version     # debe decir 9.x o 10.x
```

**Paso 2. Clonar el repositorio** (solo la primera vez)

```bash
git clone https://github.com/MaxVasquezR/clinica-jesus-del-norte.git
cd clinica-jesus-del-norte
```

**Paso 3. Levantar el backend** (terminal 1, se deja abierta)

```bash
cd backend
chmod +x mvnw    # solo la primera vez, si aparece "Permission denied"
./mvnw
```

**Paso 4. Levantar el frontend** (terminal 2: otra pestaña de la terminal)

Una terminal nueva empieza en otra carpeta: hay que ubicarse donde se clonó el repositorio y entrar a `frontend`:

```bash
cd clinica-jesus-del-norte/frontend
dotnet run
```

En WSL se usa el navegador de Windows para abrir las direcciones.

### Cuándo está listo cada uno

| Programa | Está listo cuando aparece | Primera vez |
|----------|---------------------------|-------------|
| JHipster (backend) | `Application 'citasync' is running!` | Tarda varios minutos: Maven descarga las dependencias, descarga Node, instala los paquetes de la interfaz y la compila. Liquibase crea la base con los datos de ejemplo. Las líneas `[ERROR] npm notice` o `npm warn` son avisos normales de npm |
| Blazor (frontend) | `Now listening on: http://localhost:5080` | Descarga los paquetes de .NET |

Con los dos encendidos, abrir **http://localhost:5080** (Blazor) o **http://localhost:9999** (interfaz de JHipster). Ver [Direcciones del sistema](#direcciones-del-sistema).

### Detener y volver a los datos iniciales

**Detener:** `Ctrl + C` en cada terminal (primero Blazor, luego JHipster).

Los datos se guardan entre ejecuciones: lo que se registre hoy sigue ahí la próxima vez que se levante JHipster. **Para volver a los datos iniciales**, con JHipster detenido y desde la carpeta `clinica-jesus-del-norte`, borrar la base; al volver a levantar JHipster se crea de nuevo con los datos de ejemplo:

```powershell
Remove-Item -Recurse -Force backend\h2db   # Windows (PowerShell)
```

```bash
rm -rf backend/h2db                         # Linux, macOS o WSL
```

## Direcciones del sistema

| Recurso | URL | Para qué | Cómo entrar |
|---------|-----|----------|-------------|
| Interfaz Blazor | http://localhost:5080 | Pantallas del personal de la clínica | Cualquier usuario de la [tabla de usuarios](#usuarios-y-contraseñas) |
| Interfaz web de JHipster | http://localhost:9999 | Página de inicio de JHipster, CRUD de las 17 entidades y menú Administración | `admin` / `CitaSync2026` |
| Swagger UI | http://localhost:9999/swagger-ui/index.html | Probar la API | Botón **Authorize** con el token del login |
| Consola H2 | http://localhost:9999/h2-console | Ver las tablas y los datos | Botón **Connect** (los datos de conexión ya vienen cargados) |
| API REST | http://localhost:9999/api | La usan Blazor, la interfaz de JHipster y Postman | Cabecera `Authorization: Bearer {token}` |

## Usuarios y contraseñas

**Contraseña de todos los usuarios: `CitaSync2026`**

| Usuario | Contraseña | Rol | Persona | Estado | Qué puede hacer |
|---------|------------|-----|---------|--------|-----------------|
| `admin` | `CitaSync2026` | Administrador | Pedro Ramírez Soto | Activo | Usuarios, médicos, horarios, catálogos, reportes, el CRUD `/api/admin` y la interfaz web de JHipster |
| `recepcion` | `CitaSync2026` | Recepcionista | María Torres Vega | Activo | Pacientes y citas: reservar, confirmar, registrar llegada, cancelar |
| `lvargas` | `CitaSync2026` | Recepcionista | Lucía Vargas Soto | Activo | Igual que `recepcion` (segundo turno) |
| `enfermeria` | `CitaSync2026` | Enfermera | Elena Flores Ríos | Activo | Triaje |
| `rhuanca` | `CitaSync2026` | Enfermera | Rosa Huanca Flores | Activo | Triaje |
| `cmendoza` | `CitaSync2026` | Médico | Carla Mendoza Ruiz (Cardiología) | Activo | Atención, diagnósticos y receta de **sus** citas |
| `jsalazar` | `CitaSync2026` | Médico | Jorge Salazar Quispe (Pediatría) | Activo | Atención de sus citas |
| `atorres` | `CitaSync2026` | Médico | Ana Torres Vidal (Traumatología y Medicina General) | Activo | Atención de sus citas |
| `pgomez` | `CitaSync2026` | Médico | Patricia Gómez Herrera (Ginecología) | Activo | Atención de sus citas |
| `mcastillo` | `CitaSync2026` | Médico | Miguel Ángel Castillo Rojas (Medicina General) | Activo | Atención de sus citas |
| `caja` | `CitaSync2026` | Cajero | Julio Palacios Ñique | Activo | Pagos, anulaciones y reembolsos |
| `mrojas` | `CitaSync2026` | Cajero | Marco Rojas Díaz | **Desactivado** | No puede iniciar sesión: "El usuario está desactivado" |
| `kleon` | `CitaSync2026` | Recepcionista | Karina León Paz | **Bloqueado** | Tres intentos fallidos: bloqueada hasta mañana a las 23:59. `admin` la desbloquea |

## Recorrido por las interfaces

### Interfaz Blazor (http://localhost:5080)

Es la interfaz de la clínica. Iniciar sesión, por ejemplo, con `recepcion` / `CitaSync2026`. Cada rol ve solo sus módulos: Recepción trabaja pacientes y citas, Enfermería el triaje, el médico la atención de sus citas, Caja los pagos y Administración todo lo anterior más médicos, horarios, catálogos, usuarios y reportes.

### Interfaz web de JHipster (http://localhost:9999)

Es la interfaz que genera JHipster en Angular, servida por el mismo backend:

1. Al abrir http://localhost:9999 aparece la página de inicio de JHipster ("¡Bienvenido, Java Hipster!").
2. Pulsar **iniciar sesión** e ingresar `admin` / `CitaSync2026`.
3. Menú **Entidades**: el CRUD de las 17 tablas del JDL (listado paginado y ordenable, detalle, creación y edición) sobre `/api/admin`. Los campos de auditoría los llena el backend.
4. Menú **Administración**: Métricas, Salud, Configuración, Logs, API (Swagger) y **Base de datos**, que abre la consola H2 en una pestaña nueva.

Solo el rol Administrador puede usar el CRUD y el menú Administración; con otro usuario la interfaz carga pero el backend responde 403 a esos datos. Las reglas de la clínica (horarios, flujo de la cita, pagos) están en la API `/api/...` que usa Blazor.

### Swagger UI (http://localhost:9999/swagger-ui/index.html)

Ejecutar `POST /api/auth/login` con `{ "username": "admin", "contrasena": "CitaSync2026" }`, copiar el `token` de la respuesta, pulsar **Authorize** y pegarlo. Desde ahí se puede probar cualquier endpoint.

### Consola H2 y dónde están los datos

Los datos viven en la base H2 del backend JHipster, en el archivo `backend/h2db/citasync.mv.db`. Esa carpeta no se sube al repositorio: cada integrante tiene su propia copia, que Liquibase crea al arrancar JHipster.

Con JHipster encendido, abrir http://localhost:9999/h2-console (o, en la interfaz de JHipster, **Administración → Base de datos**). La configuración ya viene cargada; solo pulsar **Connect**:

| Campo | Valor |
|-------|-------|
| Saved Settings | `CitaSync - base H2 de JHipster` (ya viene seleccionado) |
| JDBC URL | `jdbc:h2:file:./h2db/citasync` |
| User Name | `citasync` |
| Password | *(vacío)* |

A la izquierda aparecen las 17 tablas del JDL (`PERSONA`, `PACIENTE`, `CITA_MEDICA`…) y las de control de Liquibase (`DATABASECHANGELOG`, `DATABASECHANGELOGLOCK`). Al hacer clic en una tabla se escribe su `SELECT` y con **Run** se ven los datos. También se puede escribir una consulta:

```sql
SELECT codigo_cita, estado, usuario_creacion, usuario_actualizacion FROM cita_medica ORDER BY id;
```

En la base los estados se guardan en mayúsculas (`EN_TRIAJE`); la API los devuelve como los ve la interfaz (`EnTriaje`). Las fechas se guardan en UTC y la API las muestra en hora de Lima.

## Datos de prueba

Al crear la base, Liquibase carga datos de prueba de la clínica desde [`backend/src/main/resources/config/liquibase/fake-data`](backend/src/main/resources/config/liquibase/fake-data) (un CSV por tabla). Son los **datos iniciales**: cambian a medida que se usa el sistema, y para volver a ellos basta con borrar la base (ver [Detener y volver a los datos iniciales](#detener-y-volver-a-los-datos-iniciales)). Los datos actuales se ven en la [consola H2](#consola-h2-y-dónde-están-los-datos) o en el menú **Entidades** de la interfaz de JHipster.

Las fechas de las citas son relativas al día en que se crea la base: las atendidas están en la **semana pasada**, las que se están atendiendo son de **hoy** y las pendientes, de la **próxima semana**. Así siempre hay citas pasadas, en curso y futuras, sin importar cuándo se levante el proyecto.

### Qué hay en cada tabla

| Tabla | Registros al crear la base | Situaciones que cubre |
|-------|:---------:|-----------------------|
| `rol` | 5 | Los cinco roles del sistema |
| `usuario` | 13 | Activos, uno desactivado y uno bloqueado |
| `persona` | 25 | DNI, carnet de extranjería y pasaporte; personal que también es paciente |
| `paciente` | 12 | Con y sin seguro, con alergias, un niño, extranjeros y uno dado de baja |
| `medico` | 6 | Con una y dos especialidades; uno dado de baja |
| `especialidad` | 6 | Una dada de baja |
| `medico_especialidad` | 8 | Vínculos activos e inactivos |
| `horario_medico` | 30 | Turnos de mañana y tarde, sábados y bloques desactivados |
| `aseguradora` | 5 | Una dada de baja |
| `cie10` | 18 | Uno dado de baja |
| `cita_medica` | 17 | Los 7 estados del flujo |
| `historial_cita` | 52 | Cada cambio de estado con su usuario |
| `triaje` | 7 | Prioridades Baja, Media y Alta |
| `atencion_medica` | 6 | Completadas, una suspendida y una en curso |
| `atencion_diagnostico` | 6 | Principal y secundario |
| `receta_detalle` | 5 | Una o dos medicinas por atención |
| `pago_transaccion` | 6 | Boleta, factura, anulado con reemplazo y reembolsado |

### Registros que usan los escenarios

Estado de cada registro recién creada la base; los usuarios están en [Usuarios y contraseñas](#usuarios-y-contraseñas).

| Registro | Situación inicial | Escenarios |
|----------|-------------------|:----------:|
| Paciente PAC-2026-0001, DNI 40000001 (Juan Carlos Pérez Rojas) | Activo | 2 |
| Paciente PAC-2026-0010 (Ricardo Salinas Vera) | **Dado de baja** | 6 |
| Médica Carla Mendoza Ruiz · Cardiología (S/ 120.00) | Lun a Sáb 08:00-14:00, citas de 30 min | 3, 5, 9 |
| Médico Jorge Salazar Quispe · Pediatría | Lun a Sáb 08:00-14:00; domingo **desactivado** | 4, 10 |
| Médico Hugo Ramírez Paz · Oftalmología | **Dado de baja** | 6 |
| Cita CJN-2026-0001 | Confirmada, próximo día de atención | Postman |
| Cita CJN-2026-0002 | Finalizada, con pago vigente | 14 |
| Cita CJN-2026-0008 | Cancelada | 13 |
| Cita CJN-2026-0010 | En triaje, con Carla Mendoza | 9, 10 |
| Cita CJN-2026-0011 | En atención, con Miguel Ángel Castillo | 11, 12 |
| Cita CJN-2026-0012 | Confirmada; la paciente ya llegó | 8 |
| Citas CJN-2026-0014 y CJN-2026-0015 | Solicitadas | 7 |

## Escenarios para probar

Los escenarios 1 a 20 se pueden hacer desde la interfaz Blazor (http://localhost:5080), desde Swagger o con Postman; los 21 y 22, en la interfaz web de JHipster (http://localhost:9999). La contraseña siempre es `CitaSync2026`. Conviene hacerlos con la base recién creada (ver [Detener y volver a los datos iniciales](#detener-y-volver-a-los-datos-iniciales)).

| # | Iniciar sesión como | Qué hacer | Resultado esperado |
|:-:|---------------------|-----------|--------------------|
| 1 | `recepcion` | Registrar un paciente nuevo con DNI 40000020 | Se crea con el siguiente código `PAC-…` y la auditoría dice `recepcion` |
| 2 | `recepcion` | Registrar un paciente con DNI 40000001 | Rechazado (409): ese documento ya es paciente |
| 3 | `recepcion` | Reservar una cita con Carla Mendoza para un día hábil de la próxima semana a las 11:00 | Se crea en estado Solicitada con la tarifa de Cardiología |
| 4 | `recepcion` | Reservar con Jorge Salazar un domingo | Rechazado (422): su horario del domingo está desactivado |
| 5 | `recepcion` | Reservar con Carla Mendoza a la misma hora que otra cita suya | Rechazado (409): posible overbooking |
| 6 | `recepcion` | Reservar con el médico Hugo Ramírez o para el paciente PAC-2026-0010 | Rechazado (422): están dados de baja |
| 7 | `recepcion` | Confirmar la cita CJN-2026-0014 y cancelar la CJN-2026-0015 con un motivo | Pasan a Confirmada y Cancelada; el historial guarda cada cambio |
| 8 | `enfermeria` | Registrar el triaje de la cita CJN-2026-0012 (la paciente ya llegó) | La cita pasa a En triaje |
| 9 | `cmendoza` | Iniciar la atención de la cita CJN-2026-0010, agregar un diagnóstico y completarla | La cita pasa a En atención y luego a Finalizada |
| 10 | `jsalazar` | Intentar registrar la atención de la cita CJN-2026-0010 | Rechazado (403): solo el médico asignado puede atenderla; puede verla, pero no modificarla |
| 11 | `mcastillo` | En la cita CJN-2026-0011 agregar una receta y completar la atención | La cita queda Finalizada |
| 12 | `caja` | Cobrar la cita CJN-2026-0011 con factura y sin RUC | Rechazado (400): la factura exige RUC y razón social |
| 13 | `caja` | Cobrar la cita CJN-2026-0008 | Rechazado (422): está cancelada |
| 14 | `caja` | Cobrar dos veces la cita CJN-2026-0002 | Rechazado (409): ya tiene un pago vigente |
| 15 | `mrojas` | Iniciar sesión | Rechazado (401): usuario desactivado |
| 16 | `kleon` | Iniciar sesión | Rechazado (401): bloqueada; luego `admin` usa "desbloquear" y ya puede entrar |
| 17 | `recepcion` | Iniciar sesión con una contraseña incorrecta tres veces | Al tercer intento la cuenta queda bloqueada 15 minutos |
| 18 | `recepcion` | Registrar una especialidad | Rechazado (403): "Roles permitidos: Administrador" |
| 19 | `admin` | Ver el reporte de citas e ingresos por médico | Una fila por médico activo con totales y lo recaudado |
| 20 | `admin` | Consultar `/api/admin/cita-medicas` en Swagger | El CRUD generado por JHipster con todas las citas |
| 21 | `admin` (interfaz JHipster) | Entrar a **Entidades → Cita Medica** | El listado paginado de las citas con su auditoría |
| 22 | `admin` (interfaz JHipster) | Abrir **Administración → Base de datos** | Se abre la consola H2 en una pestaña nueva; con **Connect** se ven las 17 tablas |

---

## Arquitectura

```text
┌──────────────────────────────────────────────────┐        ┌──────────────────────────────┐
│ BACKEND  (carpeta backend)                       │  HTTP  │ FRONTEND  (carpeta frontend) │
│ Java + Spring Boot + JHipster                    │◄──────►│ Blazor: C#, HTML y CSS       │
│ http://localhost:9999                            │  JWT   │ http://localhost:5080        │
│  · API REST de la clínica /api/...  + JWT        │        └──────────────────────────────┘
│  · CRUD generado por JHipster /api/admin/...     │
│  · Interfaz web de JHipster (Angular) en /       │
│  · Liquibase: crea las 17 tablas y carga datos   │
│  · Base H2: backend/h2db (/h2-console)           │
└──────────────────────────────────────────────────┘
```

El backend expone dos APIs sobre las mismas tablas y sirve la interfaz web de JHipster:

| Parte | Rutas | Para qué |
|-------|-------|----------|
| API de la clínica | `/api/auth`, `/api/pacientes`, `/api/citas`… | La usan Blazor y Postman. Aplica las reglas de negocio (horarios, cruces, flujo de estados, pagos) y los permisos por rol. |
| CRUD generado por JHipster | `/api/admin/<entidad>` | Las 17 entidades del JDL con paginación y filtros, tal como las genera JHipster. Solo Administración. |
| Interfaz web de JHipster | `/`, `/login`, `/paciente`, `/admin/...` | Angular compilado por Maven y servido por Spring Boot. Usa `/api/authenticate`, `/api/account` y el CRUD `/api/admin`. |

| Tecnología | Uso |
|------------|-----|
| Java 21 + Spring Boot 4 + JHipster 9.4 | Backend generado desde el JDL: entidades JPA, repositorios, servicios y API REST |
| Angular 22 (generado por JHipster) | Interfaz web de JHipster: página de inicio, CRUD de las entidades y menú de administración |
| H2 (archivo) | Base de datos del backend |
| Liquibase | Crea las tablas, restricciones e índices y carga los datos de ejemplo |
| Spring Security + JWT | Access token de 30 minutos y refresh token de 7 días |
| springdoc / Swagger UI | Documentación interactiva de la API |
| Blazor con C#, HTML y CSS (.NET 9 o 10) | Frontend para el personal: páginas Razor (HTML con C#), estilos en `wwwroot/css/clinica.css` y cliente HTTP de la API REST |
| Postman / Newman | 94 pruebas funcionales de la API |
| JUnit 5, Spring Test, ArchUnit | 539 pruebas automáticas del backend |

## Modelo de datos

El modelo está en [`backend/citasync.jdl`](backend/citasync.jdl): la configuración de la aplicación JHipster, 17 entidades y 10 enumeraciones. Para ver el diagrama de JHipster, pegar el archivo en [JDL-Studio](https://start.jhipster.tech/jdl-studio/). El diagrama con todas las columnas, tal como las crea JHipster en la base (tipos, PK, FK, UK y auditoría), está en [`docs/diagrama-entidad-relacion.png`](docs/diagrama-entidad-relacion.png); su fuente Mermaid es [`docs/diagrama-entidad-relacion.mmd`](docs/diagrama-entidad-relacion.mmd).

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

- Las tablas siguen las convenciones de JHipster: `snake_case`, claves foráneas `<relacion>_id` y enums guardados en mayúsculas.
- Todas las tablas tienen `fecha_creacion`, `usuario_creacion`, `fecha_actualizacion` y `usuario_actualizacion`. Las llena la auditoría de Spring Data JPA con el usuario del token (`SISTEMA` en los datos iniciales y en el login).
- No se usa la gestión de usuarios de JHipster (`jhi_user`), porque esas tablas no llevan esta auditoría. El inicio de sesión usa las entidades `Usuario` y `Rol` del JDL, también en la interfaz web de JHipster.
- Las relaciones muchos a muchos (`medico_especialidad`, `atencion_diagnostico`) son entidades propias para que también tengan auditoría.
- Paciente, médico y usuario comparten la tabla `persona`; una persona se registra una sola vez por documento.
- No se borra nada físicamente: las bajas ponen `activo = false`.
- Lo que el JDL no puede expresar está en el changelog [`20261201000000_reglas_citasync.xml`](backend/src/main/resources/config/liquibase/changelog/20261201000000_reglas_citasync.xml): unicidad compuesta (documento, médico + especialidad, atención + CIE-10), índices de búsqueda, restricciones `CHECK` en montos, precios y duraciones, y el ajuste de las fechas de las citas de ejemplo.

## Flujo de la cita y reglas

```mermaid
stateDiagram-v2
    [*] --> Solicitada: Recepción reserva
    Solicitada --> Confirmada: Recepción confirma
    Confirmada --> EnTriaje: Enfermería registra triaje
    Confirmada --> NoAsistio: Recepción
    EnTriaje --> EnAtencion: Médico inicia atención
    EnAtencion --> Finalizada: Médico completa o suspende
    Solicitada --> Cancelada
    Confirmada --> Cancelada
    EnTriaje --> Cancelada
    EnAtencion --> Cancelada
    Finalizada --> [*]
    Cancelada --> [*]
    NoAsistio --> [*]
```

Cada cambio de estado queda en `historial_cita` con el usuario que lo hizo. Reglas:

- La cita debe caer dentro de un horario activo del médico y no cruzarse con otra cita suya (409 si hay cruce).
- El médico tiene que atender la especialidad elegida, y el paciente, el médico y la especialidad deben estar activos.
- El precio se congela al reservar: si luego cambia la tarifa, la cita conserva su precio.
- El triaje solo se registra cuando el paciente ya llegó.
- Solo el médico asignado puede atender la cita; para completarla necesita exactamente un diagnóstico principal. Para suspenderla debe indicar el motivo en la evolución.
- Una cita solo puede tener un pago vigente; no se cobra una cita cancelada o en la que el paciente no asistió. Para anular o reembolsar hay que dar el motivo.
- Los estados `EnTriaje`, `EnAtencion` y `Finalizada` no se pueden poner a mano (422).

Estas reglas están en los servicios de JHipster, en [`service/clinica`](backend/src/main/java/pe/jesusdelnorte/citasync/service/clinica).

## Seguridad

- `POST /api/auth/login` devuelve un access token JWT (30 minutos) y un refresh token (7 días).
- `POST /api/auth/refresh` entrega un par nuevo. El refresh token usado deja de servir y en la base solo se guarda su hash SHA-256.
- El token se envía en la cabecera `Authorization: Bearer {token}`. En Swagger UI se usa el botón **Authorize**.
- La interfaz web de JHipster inicia sesión con `POST /api/authenticate` contra las mismas tablas `usuario` y `rol`.
- El filtro propio `@RolPermitido` (`FiltroRolInterceptor`) responde 401 sin sesión y 403 si el rol no alcanza, indicando qué rol puede hacerlo.
- Un token deja de servir si el usuario se desactiva o cambia de rol (`SesionActivaJwtConverter`).
- Tres contraseñas incorrectas bloquean la cuenta 15 minutos.
- Las contraseñas se guardan con BCrypt.

| Ruta | Acceso |
|------|--------|
| `POST /api/auth/login`, `POST /api/auth/refresh`, `POST /api/authenticate` | Público |
| `/`, `/index.html`, `/content/**` (interfaz web de JHipster) | Público: la interfaz carga sin sesión; los datos piden iniciar sesión |
| `/swagger-ui/`, `/v3/api-docs/`, `/management/health`, `/management/info` | Público (documentación y estado) |
| `/h2-console/**` | Público solo en el perfil de desarrollo |
| `/api/**` | Token válido; luego `@RolPermitido` según el endpoint |
| `/api/admin/**` (CRUD generado) y `/management/**` | Solo Administrador |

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
| Reportes | `GET /api/reportes/citas-por-medico?desde=2026-11-01&hasta=2026-12-31` |
| CRUD JHipster | `GET POST /api/admin/<entidad>`, `GET PUT PATCH DELETE /api/admin/<entidad>/{id}` (por ejemplo `/api/admin/cita-medicas`) |
| Sesión de la interfaz JHipster | `POST /api/authenticate`, `GET /api/account` |

En los `DELETE` de la API de la clínica se hace una baja lógica, salvo en citas, donde el `DELETE` cancela la cita.

Todas las respuestas de la API de la clínica tienen el mismo formato:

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
| 401 | Sin token, token vencido, credenciales incorrectas, usuario desactivado o bloqueado |
| 403 | El rol no tiene permiso |
| 404 | El registro no existe |
| 409 | Duplicado, cruce de horario o pago vigente |
| 422 | Se incumple una regla de negocio |

### Ejemplos con cURL

```bash
# Iniciar sesión y guardar el token
TOKEN=$(curl -s -X POST http://localhost:9999/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"recepcion","contrasena":"CitaSync2026"}' | jq -r .data.token)

# Registrar un paciente
curl -X POST http://localhost:9999/api/pacientes \
  -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" \
  -d '{"persona":{"tipoDocumento":"DNI","numeroDocumento":"40000020","nombres":"Rosa","apellidos":"Quispe Lima","sexo":"Femenino"}}'

# Reservar una cita (la fecha va en hora de Lima y debe caer en el horario del médico)
curl -X POST http://localhost:9999/api/citas \
  -H "Authorization: Bearer $TOKEN" -H "Content-Type: application/json" \
  -d '{"pacienteId":1,"medicoId":1,"especialidadId":1,"fechaHoraCita":"2027-01-05T11:00:00","motivoConsulta":"Control"}'

# Historial de una cita
curl http://localhost:9999/api/citas/2/historial -H "Authorization: Bearer $TOKEN"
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

---

## Pruebas

### Colección de Postman

1. Levantar JHipster con la base recién creada (borrar `backend/h2db` si ya se usó).
2. Importar [`postman/CitaSync_API_Tests.json`](postman/CitaSync_API_Tests.json).
3. Ejecutar la colección completa con el Runner, en orden. La carpeta 01 inicia sesión con cada rol y guarda los tokens.

También se puede correr desde la consola, desde la carpeta `clinica-jesus-del-norte`:

```bash
npx newman run postman/CitaSync_API_Tests.json      # Linux, macOS o WSL
```

```powershell
npx newman run postman\CitaSync_API_Tests.json      # Windows (PowerShell)
```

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

Resultado contra el backend JHipster con los datos de ejemplo: 94 solicitudes y 547 aserciones, sin fallos.

### Pruebas automáticas de JHipster

El backend trae además 539 pruebas automáticas (JUnit): 129 unitarias y 410 de integración. Las de integración prueban el CRUD que genera JHipster para las 17 entidades, el inicio de sesión, la validación del JWT, la entrega de la interfaz web y la arquitectura por capas (ArchUnit). Corren sobre una base H2 aparte, así que no tocan los datos de ejemplo:

```bash
cd backend && ./mvnw verify        # Linux, macOS o WSL
```

```powershell
cd backend; .\mvnw.cmd verify      # Windows (PowerShell)
```

Resultado: `Tests run: 129, Failures: 0` y `Tests run: 410, Failures: 0`, `BUILD SUCCESS`.

## Capturas

### Interfaz Blazor

Citas vistas por Recepción: agenda, triaje, pago e historial con el usuario de cada paso.

![Citas](docs/capturas/04-citas-recepcion.png)

Atención médica con diagnóstico CIE-10 y receta.

![Atención médica](docs/capturas/05-atencion-medico.png)

### Interfaz web de JHipster

Página de inicio de JHipster en http://localhost:9999.

![Inicio de JHipster](docs/capturas/09-jhipster-inicio.png)

CRUD generado por JHipster (menú **Entidades**): listado de pacientes con los campos de auditoría.

![Entidades de JHipster](docs/capturas/10-jhipster-entidades.png)

Menú **Administración**, con el acceso a la consola H2 en **Base de datos**.

![Administración de JHipster](docs/capturas/11-jhipster-administracion.png)

### Swagger y base de datos

Swagger UI de JHipster con el botón Authorize.

![Swagger](docs/capturas/07-swagger.png)

Consola H2 de JHipster con las tablas del JDL.

![Consola H2](docs/capturas/08-consola-h2.png)

Más capturas en [`docs/capturas`](docs/capturas).

## Estructura del proyecto

```text
docs/                               Diagrama entidad-relación y capturas
postman/                            Colección de pruebas
backend/                            BACKEND: Java + Spring Boot + JHipster (puerto 9999)
├── README.md                       Cómo ejecutarlo y credenciales
├── citasync.jdl                    Modelo JDL (abrir en JDL-Studio); de aquí se generó el backend
├── .jhipster/                      Definición de cada entidad, la usa JHipster al regenerar
├── src/main/java/pe/jesusdelnorte/citasync/
│   ├── domain/                     Entidades JPA generadas (con auditoría)
│   ├── repository/                 Repositorios Spring Data generados, con las consultas de la clínica
│   ├── service/                    Servicios, DTO y mappers generados (CRUD de /api/admin)
│   ├── service/clinica/            Reglas de negocio de la clínica, DTO y errores
│   ├── web/rest/                   Controladores CRUD generados (/api/admin)
│   ├── web/rest/clinica/           API de la clínica, filtro de roles y manejo de errores
│   ├── web/filter/                 SpaWebFilter: entrega la interfaz web de JHipster
│   ├── security/                   JWT, sesión vigente y usuarios de la tabla usuario
│   └── config/                     Configuración de Spring, seguridad, Swagger y archivos de la interfaz
├── src/main/webapp/                Interfaz web de JHipster (Angular): inicio, CRUD de /api/admin y administración
├── src/main/resources/config/liquibase/
│   ├── changelog/                  Tablas generadas por JHipster y reglas extra
│   └── fake-data/                  Datos de ejemplo de la clínica (un CSV por tabla)
└── pom.xml, package.json           Construcción con Maven; Maven también compila la interfaz Angular
frontend/                           FRONTEND: Blazor con C#, HTML y CSS (puerto 5080)
├── README.md                       Cómo ejecutarlo y credenciales
├── ClinicaJesusDelNorte.slnx       Solución de Visual Studio
├── Components/Pages/               Pantallas: login, inicio, pacientes, citas, médicos, especialidades
├── Components/Layout/              Menú y estructura de las páginas
├── Components/Services/            Cliente HTTP de la API REST de JHipster y sesión con el token
├── Models/                         DTO y enums que intercambia con JHipster
├── wwwroot/                        CSS (clinica.css) e imágenes
├── appsettings.json                Dirección del backend (JHipster:Url = http://localhost:9999/)
└── Program.cs                      Configuración de la aplicación
```

## Problemas frecuentes

| Problema | Solución |
|----------|----------|
| `java` no se reconoce, `JAVA_HOME` no definido o versión antigua | Instalar el JDK 21 y abrir una terminal nueva |
| El primer `./mvnw` falla al descargar Node o los paquetes npm | Revisar la conexión a internet y volver a ejecutarlo |
| http://localhost:9999 no muestra la página de JHipster | Se levantó sin compilar la interfaz: detener JHipster y volver a ejecutar `./mvnw` (o `.\mvnw.cmd`) sin `-Dskip.npm` |
| En la interfaz de JHipster no aparece el menú Administración o las entidades dan error | Hay que iniciar sesión con `admin`: el CRUD y la administración son solo para el rol Administrador |
| Blazor dice "No se pudo conectar con el backend JHipster" | JHipster no está encendido: levantarlo primero en el puerto 9999 |
| El puerto 9999 está ocupado | Cerrar el programa que lo usa (por ejemplo, otro JHipster abierto en otra terminal) o cambiar `server.port` en `application-dev.yml` y `JHipster:Url` en Blazor |
| JHipster no arranca: "Database may be already in use" | Otro JHipster tiene abierta la base `h2db`: cerrarlo con `Ctrl + C` y volver a levantar |
| El puerto 5080 está ocupado | Cerrar el programa que lo usa o cambiar `applicationUrl` en `frontend/Properties/launchSettings.json` |
| Postman da 409 al repetir la colección | Detener JHipster, borrar `backend/h2db` y volver a levantarlo |
| La cita CJN-2026-0001 dice "fecha debe ser futura" | La base se creó hace días; borrar `h2db` para que las fechas se acomoden de nuevo |
| JHipster no arranca: "Validation Failed: checksum" de Liquibase | Se cambió un changelog o un CSV después de crear la base; borrar `h2db` |
| La consola H2 conecta pero no hay tablas | Se cambió la JDBC URL: debe ser `jdbc:h2:file:./h2db/citasync` (con otra ruta, H2 crea una base nueva vacía) |
