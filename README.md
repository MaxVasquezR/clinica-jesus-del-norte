# Clínica Jesús del Norte - CitaSync

Sistema de citas médicas para la Clínica Jesús del Norte.

- **Backend:** **Java con Spring Boot y JHipster**, mediante una **API REST** con seguridad JWT por roles. JHipster genera el proyecto desde el modelo JDL, guarda los datos en su base **H2** (visible en http://localhost:9999/h2-console) y con **Liquibase** crea las tablas y carga los datos de ejemplo.
- **Frontend:** **Blazor con C#, HTML y CSS**, para el personal de la clínica. Consume la API REST de JHipster y no tiene base de datos propia.
- **Interfaz de JHipster:** la página de inicio de JHipster (Angular) en http://localhost:9999, con el CRUD de las 17 entidades para el administrador.

| Capa | Tecnologías | Carpeta | Dirección |
|------|-------------|---------|-----------|
| Backend | Java 21, Spring Boot y JHipster; API REST con JWT | `backend` | http://localhost:9999/api |
| Interfaz JHipster | Angular generado por JHipster | `backend/src/main/webapp` | http://localhost:9999 |
| Base de datos | H2 (dentro de JHipster), creada con Liquibase | `backend/h2db` | http://localhost:9999/h2-console |
| Frontend | Blazor con C#, HTML y CSS | `frontend` | http://localhost:5080 |

Proyecto final del curso Desarrollo de Servicios Web (IDAT, 2026).

## Integrantes

- Max Ayrton Vásquez Ruiz
- Luz Gabriela Cochachin Camacllanqui
- Brayan Luis Carpio Alegre
- Alexander Navas Rivadeneyra
- Danny Daniela Relaiza Bances

Docente: Luis Eduardo Namuche Maldonado

Repositorio: https://github.com/MaxVasquezR/clinica-jesus-del-norte

## Contenido

1. [Proceso resumido](#proceso-resumido)
2. [Requisitos](#requisitos)
3. [Comandos de ejecución](#comandos-de-ejecución)
4. [Usuarios y contraseñas](#usuarios-y-contraseñas)
5. [Datos de ejemplo en la base](#datos-de-ejemplo-en-la-base)
6. [Escenarios para probar](#escenarios-para-probar)
7. [Dónde están los datos](#dónde-están-los-datos)
8. [Arquitectura](#arquitectura)
9. [Modelo de datos](#modelo-de-datos)
10. [Flujo de la cita y reglas](#flujo-de-la-cita-y-reglas)
11. [Seguridad](#seguridad)
12. [Endpoints](#endpoints)
13. [Pruebas con Postman](#pruebas-con-postman) y [pruebas automáticas de JHipster](#pruebas-automáticas-de-jhipster)
14. [Capturas](#capturas)
15. [Estructura del proyecto](#estructura-del-proyecto)
16. [Problemas frecuentes](#problemas-frecuentes)

## Proceso resumido

### El negocio

La clínica llevaba sus citas en agendas y hojas de cálculo: había citas cruzadas con el mismo médico, pacientes duplicados y ningún registro de quién reservó, atendió o cobró. CitaSync cubre el recorrido completo del paciente:

```text
1. Recepción     registra al paciente, reserva la cita, la confirma y marca la llegada
2. Enfermería    registra el triaje (signos vitales y prioridad)
3. Médico        atiende: evolución, diagnósticos CIE-10 y receta; completa la atención
4. Caja          cobra con boleta o factura; puede anular o reembolsar
5. Administración gestiona médicos, horarios, catálogos, usuarios y reportes
```

Cada registro guarda quién lo creó y quién lo modificó (auditoría en las 17 tablas). Solo el personal usa el sistema; el paciente no inicia sesión.

### Cómo se construyó

```text
backend/citasync.jdl ──(jhipster jdl)──► Backend JHipster ──(Liquibase)──► Base H2 con 17 tablas y datos de ejemplo
                                           │
                                           └── API REST + JWT ◄──(HTTP)── Interfaz Blazor (personal de la clínica)
```

1. El modelo de datos (17 entidades, 10 enumeraciones y la configuración de la aplicación) está en [`backend/citasync.jdl`](backend/citasync.jdl).
2. JHipster genera desde ese archivo el backend completo: entidades JPA, repositorios, servicios, la API CRUD y los changelogs de Liquibase.
3. Sobre lo generado se agregaron las reglas de la clínica (horarios, flujo de la cita, pagos), el inicio de sesión con las tablas `usuario` y `rol`, y la API que usa la interfaz.
4. Al arrancar JHipster por primera vez, Liquibase crea la base H2 y carga los datos de ejemplo de la clínica.
5. Blazor muestra las pantallas y hace todas sus lecturas y escrituras en la API de JHipster.

## Requisitos

| Programa | Versión | Para qué | Cómo comprobarlo |
|----------|---------|----------|------------------|
| Java JDK | 21 | Ejecutar el backend JHipster | `java -version` |
| .NET SDK | 9 o 10 | Ejecutar la interfaz Blazor | `dotnet --version` |
| Node.js (opcional) | 20 o superior | Correr las pruebas de Postman con Newman | `node --version` |

No hace falta instalar ninguna base de datos: H2 viene dentro de JHipster. Maven tampoco: el proyecto trae `mvnw`, que lo descarga solo.

Para instalar el JDK 21 en Windows: `winget install EclipseAdoptium.Temurin.21.JDK` (o descargarlo de https://adoptium.net). Después hay que abrir una terminal nueva.

## Comandos de ejecución

Se levantan dos programas, cada uno en su propia terminal y en este orden: **primero JHipster (backend), después Blazor (interfaz)**.

**Antes de copiar, fíjese en qué terminal está**, porque los comandos de una no funcionan en la otra:

| Si el prompt se ve así | Está en | Use la sección |
|------------------------|---------|----------------|
| `PS C:\Users\nombre>` | PowerShell de Windows | [En Windows (PowerShell)](#en-windows-powershell) |
| `usuario@PC:~$` | bash (Linux, macOS o **WSL**) | [En Linux, macOS o WSL](#en-linux-macos-o-wsl-terminal-bash) |

En bash, `.\mvnw.cmd` falla ("command not found"): ahí se escribe `./mvnw`. Java debe estar instalado en el mismo sistema donde se ejecuta JHipster: si el JDK 21 está en WSL y no en Windows, use la sección de Linux dentro de WSL.

### En Windows (PowerShell)

**Paso 1. Comprobar los requisitos**

```powershell
java -version        # debe decir 21
dotnet --version     # debe decir 9.x o 10.x
```

Si `java` no se reconoce, instalar el JDK 21 y cerrar y abrir PowerShell:

```powershell
winget install EclipseAdoptium.Temurin.21.JDK
```

**Paso 2. Clonar el repositorio** (solo la primera vez)

```powershell
git clone https://github.com/MaxVasquezR/clinica-jesus-del-norte.git
cd clinica-jesus-del-norte
```

**Paso 3. Levantar el backend** (carpeta `backend`, terminal 1, se deja abierta)

```powershell
cd backend
.\mvnw.cmd
```

La primera vez Maven descarga las dependencias, y también Node y los paquetes de la interfaz de JHipster dentro de `backend/target` (varios minutos, con internet). Está listo cuando aparece `Application 'citasync' is running!`. En ese momento Liquibase ya creó la base con los datos de ejemplo, y en **http://localhost:9999** se ve la página de inicio de JHipster (iniciar sesión con `admin` / `CitaSync2026` para ver el menú **Entidades**).

**Paso 4. Levantar el frontend** (carpeta `frontend`, terminal 2: abrir otra ventana de PowerShell)

```powershell
cd clinica-jesus-del-norte\frontend
dotnet run
```

Está lista cuando aparece `Now listening on: http://localhost:5080`. También se puede abrir `frontend/ClinicaJesusDelNorte.slnx` en Visual Studio y ejecutar el perfil `http`.

**Paso 5. Abrir el sistema (interfaz Blazor)**

En el navegador: **http://localhost:5080**. Iniciar sesión, por ejemplo, con usuario `recepcion` y contraseña `CitaSync2026` (todos los usuarios están en la sección [Usuarios y contraseñas](#usuarios-y-contraseñas)).

**Paso 6. Ver la base de datos (consola H2 de JHipster)**

Con JHipster encendido, abrir **http://localhost:9999/h2-console** y llenar así:

| Campo | Valor |
|-------|-------|
| Saved Settings | `CitaSync - base H2 de JHipster` (ya viene seleccionado) |
| JDBC URL | `jdbc:h2:file:./h2db/citasync` |
| User Name | `citasync` |
| Password | *(vacío)* |

Pulsar **Connect**. A la izquierda aparecen las 17 tablas; al hacer clic en una (por ejemplo `CITA_MEDICA`) se escribe su `SELECT` y con **Run** se ven los datos. También se puede escribir una consulta:

```sql
SELECT codigo_cita, estado, usuario_creacion, usuario_actualizacion FROM cita_medica ORDER BY id;
```

**Paso 7. Probar la API (Swagger de JHipster)**

Abrir **http://localhost:9999/swagger-ui/index.html**. Ejecutar `POST /api/auth/login` con `{ "username": "admin", "contrasena": "CitaSync2026" }`, copiar el `token` de la respuesta, pulsar **Authorize** y pegarlo. Desde ahí se puede probar cualquier endpoint.

**Paso 8. Detener todo:** `Ctrl + C` en cada terminal (primero Blazor, luego JHipster).

**Volver a los datos iniciales** (con JHipster detenido, desde la carpeta `clinica-jesus-del-norte`):

```powershell
Remove-Item -Recurse -Force backend\h2db
```

Al volver a ejecutar el paso 3 la base se crea de nuevo con los datos de ejemplo.

**Correr las pruebas de Postman** (con JHipster encendido y la base recién creada, desde la carpeta `clinica-jesus-del-norte`):

```powershell
npx newman run postman\CitaSync_API_Tests.json
```

### En Linux, macOS o WSL (terminal bash)

**Paso 1. Comprobar los requisitos**

```bash
java -version        # debe decir 21
dotnet --version     # debe decir 9.x o 10.x
```

Si falta Java, instalar el JDK 21 (por ejemplo `sudo apt install openjdk-21-jdk` en Ubuntu o `brew install openjdk@21` en macOS).

**Paso 2. Clonar el repositorio** (solo la primera vez)

```bash
git clone https://github.com/MaxVasquezR/clinica-jesus-del-norte.git
cd clinica-jesus-del-norte
```

**Paso 3. Levantar el backend** (carpeta `backend`, terminal 1, se deja abierta)

Desde la carpeta del repositorio (`clinica-jesus-del-norte`):

```bash
cd backend
./mvnw
```

Si aparece "Permission denied", dar permiso una vez con `chmod +x mvnw`. La primera vez también descarga Node y compila la interfaz de JHipster (varios minutos). Está listo cuando aparece `Application 'citasync' is running!`; la página de inicio de JHipster queda en **http://localhost:9999**.

**Paso 4. Levantar el frontend** (carpeta `frontend`, terminal 2: otra pestaña de la terminal)

Una terminal nueva empieza en otra carpeta: hay que ubicarse donde se clonó el repositorio y entrar a `frontend`:

```bash
cd clinica-jesus-del-norte/frontend
dotnet run
```

Está lista cuando aparece `Now listening on: http://localhost:5080`.

**Paso 5. Abrir el sistema (interfaz Blazor)**

En el navegador (en WSL se usa el navegador de Windows): **http://localhost:5080**. Iniciar sesión, por ejemplo, con usuario `recepcion` y contraseña `CitaSync2026` (todos los usuarios están en la sección [Usuarios y contraseñas](#usuarios-y-contraseñas)).

**Paso 6. Ver la base de datos (consola H2 de JHipster)**

Con JHipster encendido, abrir **http://localhost:9999/h2-console** y llenar así:

| Campo | Valor |
|-------|-------|
| Saved Settings | `CitaSync - base H2 de JHipster` (ya viene seleccionado) |
| JDBC URL | `jdbc:h2:file:./h2db/citasync` |
| User Name | `citasync` |
| Password | *(vacío)* |

Pulsar **Connect**. A la izquierda aparecen las 17 tablas; al hacer clic en una (por ejemplo `CITA_MEDICA`) se escribe su `SELECT` y con **Run** se ven los datos. También se puede escribir una consulta:

```sql
SELECT codigo_cita, estado, usuario_creacion, usuario_actualizacion FROM cita_medica ORDER BY id;
```

**Paso 7. Probar la API (Swagger de JHipster)**

Abrir **http://localhost:9999/swagger-ui/index.html**. Ejecutar `POST /api/auth/login` con `{ "username": "admin", "contrasena": "CitaSync2026" }`, copiar el `token` de la respuesta, pulsar **Authorize** y pegarlo. Desde ahí se puede probar cualquier endpoint.

**Paso 8. Detener todo:** `Ctrl + C` en cada terminal (primero Blazor, luego JHipster).

**Volver a los datos iniciales** (con JHipster detenido, desde la carpeta `clinica-jesus-del-norte`):

```bash
rm -rf backend/h2db
```

**Correr las pruebas de Postman** (con JHipster encendido y la base recién creada):

```bash
npx newman run postman/CitaSync_API_Tests.json
```

### Direcciones del sistema

| Recurso | URL | Para qué |
|---------|-----|----------|
| Interfaz Blazor | http://localhost:5080 | Pantallas del personal (iniciar sesión con un usuario de la tabla de abajo) |
| Interfaz JHipster | http://localhost:9999 | Página de inicio de JHipster; con `admin` / `CitaSync2026`, menú **Entidades** con el CRUD de las 17 tablas |
| Swagger UI | http://localhost:9999/swagger-ui/index.html | Probar la API; botón **Authorize** con el token del login |
| Consola H2 | http://localhost:9999/h2-console | Ver las tablas y los datos (botón **Connect**) |
| API JHipster | http://localhost:9999/api | La usan Blazor y Postman |

Los datos se guardan entre ejecuciones: lo que se registre hoy sigue ahí la próxima vez que se levante JHipster, hasta que se borre la carpeta `h2db`.


## Usuarios y contraseñas

**Contraseña de todos los usuarios: `CitaSync2026`**

| Usuario | Contraseña | Rol | Persona | Estado | Qué puede hacer |
|---------|------------|-----|---------|--------|-----------------|
| `admin` | `CitaSync2026` | Administrador | Pedro Ramírez Soto | Activo | Usuarios, médicos, horarios, catálogos, reportes y el CRUD `/api/admin` |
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

## Datos de ejemplo en la base

Liquibase carga estos datos la primera vez que arranca JHipster. Están en [`backend/src/main/resources/config/liquibase/fake-data`](backend/src/main/resources/config/liquibase/fake-data) (un CSV por tabla).

Las fechas de las citas son relativas al día en que se crea la base: las atendidas están en la **semana pasada**, las que se están atendiendo son de **hoy** y las pendientes, de la **próxima semana**. Así siempre hay citas pasadas, en curso y futuras, sin importar cuándo se levante el proyecto.

### Resumen

| Tabla | Registros | Situaciones que cubre |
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

### Especialidades

| Id | Especialidad | Tarifa | Estado | Médicos |
|:--:|--------------|-------:|--------|---------|
| 1 | Cardiología | S/ 120.00 | Activa | Carla Mendoza |
| 2 | Pediatría | S/ 90.00 | Activa | Jorge Salazar |
| 3 | Traumatología | S/ 110.00 | Activa | Ana Torres |
| 4 | Medicina General | S/ 60.00 | Activa | Ana Torres, Miguel Ángel Castillo |
| 5 | Ginecología | S/ 100.00 | Activa | Patricia Gómez |
| 6 | Oftalmología | S/ 95.00 | **Dada de baja** | Hugo Ramírez (dado de baja) |

### Médicos y horarios

| Id | Médico | Colegiatura | RNE | Especialidades | Horario (consultorio) | Usuario |
|:--:|--------|-------------|-----|----------------|------------------------|---------|
| 1 | Carla Mendoza Ruiz | CMP-45871 | RNE-11223 | Cardiología | Lun a Sáb 08:00-14:00, citas de 30 min (201) | `cmendoza` |
| 2 | Jorge Salazar Quispe | CMP-56210 | RNE-33445 | Pediatría | Lun a Sáb 08:00-14:00, citas de 20 min (105); domingo 09:00-12:00 **desactivado** | `jsalazar` |
| 3 | Ana Torres Vidal | CMP-67890 | RNE-55667 | Traumatología, Medicina General | Lun a Vie 14:00-20:00, citas de 30 min (310) | `atorres` |
| 4 | Patricia Gómez Herrera | CMP-71234 | RNE-22110 | Ginecología | Lun, Mié y Vie 09:00-13:00; Mar y Jue 15:00-19:00, citas de 30 min (205) | `pgomez` |
| 5 | Miguel Ángel Castillo Rojas | CMP-72345 | (sin RNE) | Medicina General (Pediatría desactivada) | Lun a Vie 07:00-13:00 y Sáb 08:00-12:00, citas de 15 min (102) | `mcastillo` |
| 6 | Hugo Ramírez Paz | CMP-38810 | RNE-09876 | Oftalmología | Lun 08:00-12:00 **desactivado** | Dado de baja, sin usuario |

### Pacientes

| Id | Código | Documento | Paciente | Nacimiento | Seguro y póliza | Alergias | Estado |
|:--:|--------|-----------|----------|------------|-----------------|----------|--------|
| 1 | PAC-2026-0001 | DNI 40000001 | Juan Carlos Pérez Rojas | 10/05/1975 | Particular | - | Activo |
| 2 | PAC-2026-0002 | DNI 40000002 | María Elena Flores Díaz | 21/09/1988 | Pacífico Seguros · POL-7788 | Penicilina | Activo |
| 3 | PAC-2026-0003 | DNI 40000004 | Luis Alberto Huamán Cárdenas | 11/02/1958 | Rímac Seguros · RIM-55120 | - | Activo (adulto mayor) |
| 4 | PAC-2026-0004 | DNI 40000005 | Sofía Valentina Paredes Ríos | 03/08/2019 | Sanitas Perú · SAN-2201 | Ibuprofeno | Activo (niña) |
| 5 | PAC-2026-0005 | DNI 40000006 | Carmen Rosa Gutiérrez Salas | 27/10/1969 | La Positiva · POS-88021 | - | Activo |
| 6 | PAC-2026-0006 | DNI 40000007 | Diego Fernando Chávez Muñoz | 30/03/1996 | Particular | Mariscos | Activo |
| 7 | PAC-2026-0007 | DNI 40000008 | Valeria Alejandra Ramos Cueva | 12/12/1993 | Particular | - | Activo |
| 8 | PAC-2026-0008 | Carnet de extranjería 001234567 | Andrés Felipe Morales Gil | 07/07/1987 | Pacífico Seguros · POL-9910 | - | Activo (extranjero) |
| 9 | PAC-2026-0009 | Pasaporte P12345678 | Emily Johnson | 25/04/1991 | Particular | Látex | Activo (extranjera) |
| 10 | PAC-2026-0010 | DNI 40000011 | Ricardo Salinas Vera | 08/08/1980 | Particular | - | **Dado de baja** |
| 11 | PAC-2026-0011 | DNI 40000012 | Gabriela Soto Medina | 19/06/2001 | Rímac Seguros · RIM-60233 | - | Activo |
| 12 | PAC-2026-0012 | DNI 44567890 | Julio Palacios Ñique | 15/01/1990 | Particular | - | Activo (también es el cajero `caja`) |

### Citas

| Código | Cuándo | Paciente | Médico · Especialidad | Estado | Qué tiene registrado |
|--------|--------|----------|-----------------------|--------|----------------------|
| CJN-2026-0001 | Próximo día de atención, 10:30 | Juan Carlos Pérez | Carla Mendoza · Cardiología | **Confirmada** | Cita que recorre la colección de Postman de punta a punta |
| CJN-2026-0002 | Lunes pasado, 09:00 | Luis Alberto Huamán | Carla Mendoza · Cardiología | **Finalizada** | Triaje (Alta, PA 150/95), atención completada, I10 principal + R07.4, receta de 2 medicinas, pago Yape con boleta |
| CJN-2026-0003 | Martes pasado, 10:00 | Sofía Valentina Paredes | Jorge Salazar · Pediatría | **Finalizada** | Triaje (Baja, 38.2 °C), atención, J06.9, receta, pago en efectivo con boleta |
| CJN-2026-0004 | Miércoles pasado, 15:00 | Carmen Rosa Gutiérrez | Ana Torres · Traumatología | **Finalizada** | Triaje (Media), atención, S93.4 esguince, receta, pago con tarjeta y **factura** (RUC 20601234567) |
| CJN-2026-0005 | Jueves pasado, 08:00 | Diego Fernando Chávez | Miguel Ángel Castillo · Medicina General | **Finalizada** | Atención con A09, receta; pago de S/ 6.00 **anulado** por monto mal digitado y nuevo pago Plin de S/ 60.00 |
| CJN-2026-0006 | Viernes pasado, 10:00 | Valeria Alejandra Ramos | Patricia Gómez · Ginecología | **Finalizada** | Triaje (Alta, 39.1 °C), atención **suspendida** y derivada a emergencia, pago **reembolsado** |
| CJN-2026-0007 | Lunes pasado, 11:00 | Juan Carlos Pérez | Miguel Ángel Castillo · Medicina General | **No asistió** | Confirmada y luego marcada como no asistió |
| CJN-2026-0008 | Martes pasado, 12:00 | Andrés Felipe Morales | Carla Mendoza · Cardiología | **Cancelada** | Cancelada después de confirmar: "Paciente viajó fuera de Lima" |
| CJN-2026-0009 | Miércoles pasado, 09:30 | María Elena Flores | Patricia Gómez · Ginecología | **Cancelada** | Cancelada sin confirmar: "No respondió a la confirmación" |
| CJN-2026-0010 | Hoy, 08:00 | Emily Johnson | Carla Mendoza · Cardiología | **En triaje** | Llegó y tiene triaje (Media): espera que la médica inicie la atención |
| CJN-2026-0011 | Hoy, 07:30 | Julio Palacios | Miguel Ángel Castillo · Medicina General | **En atención** | Triaje y atención en curso con J06.9: falta receta y completarla |
| CJN-2026-0012 | Hoy, 08:30 | Gabriela Soto | Carla Mendoza · Cardiología | **Confirmada** | Llegó: espera el triaje |
| CJN-2026-0013 | Próximo lunes, 09:00 | Sofía Valentina Paredes | Jorge Salazar · Pediatría | **Confirmada** | Control pediátrico |
| CJN-2026-0014 | Próximo martes, 15:30 | Diego Fernando Chávez | Ana Torres · Traumatología | **Solicitada** | Falta confirmar |
| CJN-2026-0015 | Próximo jueves, 16:00 | Carmen Rosa Gutiérrez | Patricia Gómez · Ginecología | **Solicitada** | Falta confirmar |
| CJN-2026-0016 | Próximo viernes, 08:15 | Valeria Alejandra Ramos | Miguel Ángel Castillo · Medicina General | **Confirmada** | Control después de la derivación a emergencia |
| CJN-2026-0017 | Próximo miércoles, 09:00 | Luis Alberto Huamán | Carla Mendoza · Cardiología | **Confirmada** | Control de presión a las dos semanas |

### Pagos

| Transacción | Cita | Monto | Método | Comprobante | Estado | Motivo |
|-------------|------|------:|--------|-------------|--------|--------|
| TXN-…-00001 | CJN-2026-0002 | S/ 120.00 | Yape (op. 11223344) | Boleta B001-000001 | Pagado | - |
| TXN-…-00002 | CJN-2026-0003 | S/ 90.00 | Efectivo | Boleta B001-000002 | Pagado | - |
| TXN-…-00003 | CJN-2026-0004 | S/ 110.00 | Tarjeta (op. 4455) | Factura F001-000001, Inversiones Gutiérrez S.A.C. | Pagado | - |
| TXN-…-00004 | CJN-2026-0005 | S/ 6.00 | Efectivo | Boleta B001-000003 | **Anulado** | Monto mal digitado |
| TXN-…-00005 | CJN-2026-0005 | S/ 60.00 | Plin (op. 77889900) | Boleta B001-000004 | Pagado | - |
| TXN-…-00006 | CJN-2026-0006 | S/ 100.00 | Tarjeta (op. 5566) | Boleta B001-000005 | **Reembolsado** | Atención suspendida |

El código de transacción lleva la fecha del pago: `TXN-yyyyMMdd-NNNNN`.

### Catálogos

Aseguradoras: Rímac Seguros, Pacífico Seguros, Sanitas Perú, La Positiva Seguros y Oncosalud (**dada de baja**).

Diagnósticos CIE-10:

| Código | Descripción | Código | Descripción |
|--------|-------------|--------|-------------|
| I10 | Hipertensión esencial (primaria) | A09 | Diarrea y gastroenteritis de presunto origen infeccioso |
| R07.4 | Dolor en el pecho, no especificado | S93.4 | Esguince y torcedura del tobillo |
| I20.9 | Angina de pecho, no especificada | M17.9 | Gonartrosis, no especificada |
| J06.9 | Infección aguda de las vías respiratorias superiores | Z00.0 | Examen médico general |
| E11.9 | Diabetes mellitus tipo 2 sin complicaciones | J45.9 | Asma, no especificada |
| K29.7 | Gastritis, no especificada | H10.9 | Conjuntivitis, no especificada |
| M54.5 | Lumbago no especificado | N94.6 | Dismenorrea, no especificada |
| R51 | Cefalea | B34.9 | Infección viral, no especificada (**dado de baja**) |
| J18.9 | Neumonía, no especificada | N39.0 | Infección de vías urinarias |

## Escenarios para probar

Todos se pueden hacer desde la interfaz Blazor (http://localhost:5080), desde Swagger o con Postman. La contraseña siempre es `CitaSync2026`.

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

## Dónde están los datos

Los datos viven en la base H2 del backend JHipster, en el archivo `backend/h2db/citasync.mv.db`. Esa carpeta no se sube al repositorio: cada integrante tiene su propia copia, que Liquibase crea al arrancar JHipster.

Para verlos, con JHipster encendido:

1. Abrir http://localhost:9999/h2-console
2. La configuración «CitaSync - base H2 de JHipster» ya trae la JDBC URL `jdbc:h2:file:./h2db/citasync` y el usuario `citasync` (contraseña vacía): solo pulsar **Connect**.
3. A la izquierda aparecen las 17 tablas del JDL (`PERSONA`, `PACIENTE`, `CITA_MEDICA`…) y las de control de Liquibase (`DATABASECHANGELOG`, `DATABASECHANGELOGLOCK`). Por ejemplo:

   ```sql
   SELECT codigo_cita, estado, usuario_creacion, usuario_actualizacion FROM cita_medica ORDER BY id;
   ```

En la base los estados se guardan en mayúsculas (`EN_TRIAJE`); la API los devuelve como los ve la interfaz (`EnTriaje`). Las fechas se guardan en UTC y la API las muestra en hora de Lima.

## Arquitectura

```text
┌────────────────────────────────────────────────┐        ┌──────────────────────────────┐
│ BACKEND  (carpeta backend)                     │  HTTP  │ FRONTEND  (carpeta frontend) │
│ Java + Spring Boot + JHipster                  │◄──────►│ Blazor: C#, HTML y CSS       │
│ http://localhost:9999                          │  JWT   │ http://localhost:5080        │
│  · API REST de la clínica /api/...  + JWT      │        └──────────────────────────────┘
│  · CRUD generado por JHipster /api/admin/...   │
│  · Interfaz Angular de JHipster en /           │
│  · Liquibase: crea las 17 tablas y carga datos │
│  · Base H2: backend/h2db (/h2-console)         │
└────────────────────────────────────────────────┘
```

JHipster expone dos APIs sobre las mismas tablas:

| API | Rutas | Para qué |
|-----|-------|----------|
| API de la clínica | `/api/auth`, `/api/pacientes`, `/api/citas`… | La usan Blazor y Postman. Aplica las reglas de negocio (horarios, cruces, flujo de estados, pagos) y los permisos por rol. |
| CRUD generado por JHipster | `/api/admin/<entidad>` | Las 17 entidades del JDL con paginación y filtros, tal como las genera JHipster. Solo Administración. |

| Tecnología | Uso |
|------------|-----|
| Java 21 + Spring Boot 4 + JHipster 9.4 | Backend generado desde el JDL: entidades JPA, repositorios, servicios y API REST |
| H2 (archivo) | Base de datos del backend |
| Liquibase | Crea las tablas, restricciones e índices y carga los datos de ejemplo |
| Spring Security + JWT | Access token de 30 minutos y refresh token de 7 días |
| springdoc / Swagger UI | Documentación interactiva de la API |
| Blazor con C#, HTML y CSS (.NET 9 o 10) | Frontend para el personal: páginas Razor (HTML con C#), estilos en `wwwroot/css/clinica.css` y cliente HTTP de la API REST |
| Postman / Newman | 94 pruebas funcionales de la API |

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
- No se usa la gestión de usuarios de JHipster (`jhi_user`), porque esas tablas no llevan esta auditoría. El inicio de sesión usa las entidades `Usuario` y `Rol` del JDL.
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
- El filtro propio `@RolPermitido` (`FiltroRolInterceptor`) responde 401 sin sesión y 403 si el rol no alcanza, indicando qué rol puede hacerlo.
- Un token deja de servir si el usuario se desactiva o cambia de rol (`SesionActivaJwtConverter`).
- Tres contraseñas incorrectas bloquean la cuenta 15 minutos.
- Las contraseñas se guardan con BCrypt.
- El CRUD generado (`/api/admin/**`) y los endpoints de gestión de JHipster (`/management/**`) son solo para Administración.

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

## Pruebas con Postman

1. Levantar JHipster con la base recién creada (borrar `backend/h2db` si ya se usó).
2. Importar [`postman/CitaSync_API_Tests.json`](postman/CitaSync_API_Tests.json).
3. Ejecutar la colección completa con el Runner, en orden. La carpeta 01 inicia sesión con cada rol y guarda los tokens.

También se puede correr desde la consola con `npx newman run postman/CitaSync_API_Tests.json`.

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

El backend trae además 524 pruebas automáticas (JUnit): 125 unitarias y 399 de integración. Las de integración prueban el CRUD que genera JHipster para las 17 entidades, el inicio de sesión, la validación del JWT y la arquitectura por capas (ArchUnit). Corren sobre una base H2 aparte, así que no tocan los datos de ejemplo:

```bash
# Linux, macOS o WSL
cd backend
./mvnw verify
```

```powershell
# Windows (PowerShell)
cd backend
.\mvnw.cmd verify
```

Resultado: `Tests run: 125, Failures: 0` y `Tests run: 399, Failures: 0`, `BUILD SUCCESS`.

## Capturas

Citas vistas por Recepción: agenda, triaje, pago e historial con el usuario de cada paso.

![Citas](docs/capturas/04-citas-recepcion.png)

Atención médica con diagnóstico CIE-10 y receta.

![Atención médica](docs/capturas/05-atencion-medico.png)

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
│   ├── security/                   JWT, sesión vigente y usuarios de la tabla usuario
│   └── config/                     Configuración de Spring, seguridad y Swagger
├── src/main/webapp/                Interfaz Angular de JHipster (página de inicio y CRUD de /api/admin)
└── src/main/resources/config/liquibase/
    ├── changelog/                  Tablas generadas por JHipster y reglas extra
    └── fake-data/                  Datos de ejemplo de la clínica (un CSV por tabla)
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
| Blazor dice "No se pudo conectar con el backend JHipster" | JHipster no está encendido: levantarlo primero en el puerto 9999 |
| http://localhost:9999 no muestra la página de JHipster | Se levantó sin compilar la interfaz: detener JHipster y volver a ejecutar `./mvnw` (o `.\mvnw.cmd`) sin `-Dskip.npm` |
| El primer `./mvnw` falla al descargar Node o los paquetes npm | Revisar la conexión a internet y volver a ejecutarlo |
| El puerto 9999 está ocupado | Cerrar el programa que lo usa o cambiar `server.port` en `application-dev.yml` y `JHipster:Url` en Blazor |
| El puerto 5080 está ocupado | Cerrar el programa que lo usa o cambiar `applicationUrl` en `frontend/Properties/launchSettings.json` |
| Postman da 409 al repetir la colección | Detener JHipster, borrar `backend/h2db` y volver a levantarlo |
| La cita CJN-2026-0001 dice "fecha debe ser futura" | La base se creó hace días; borrar `h2db` para que las fechas se acomoden de nuevo |
| JHipster no arranca: "Validation Failed: checksum" de Liquibase | Se cambió un changelog o un CSV después de crear la base; borrar `h2db` |
| La consola H2 conecta pero no hay tablas | Se cambió la JDBC URL: debe ser `jdbc:h2:file:./h2db/citasync` (con otra ruta, H2 crea una base nueva vacía) |
