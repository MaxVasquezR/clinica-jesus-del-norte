# CitaSync - Backend JHipster (Clínica Jesús del Norte)

API REST de citas médicas hecha con **Java 21, Spring Boot y JHipster**, con seguridad JWT por roles. Los datos se guardan en una base **H2** dentro de la propia aplicación; **Liquibase** crea las 17 tablas y carga los datos de ejemplo la primera vez que arranca.

**Corre en el puerto 9999: http://localhost:9999**

Proyecto final del curso Desarrollo de Servicios Web (IDAT, 2026). La interfaz Blazor que consume esta API está en la carpeta `frontend` (ZIP aparte, con su propio README).

## Integrantes

- Max Ayrton Vásquez Ruiz
- Luz Gabriela Cochachin Camacllanqui
- Brayan Luis Carpio Alegre
- Alexander Navas Rivadeneyra
- Danny Daniela Relaiza Bances

Docente: Ing. Daniel Arias Huallullo

Repositorio: https://github.com/MaxVasquezR/clinica-jesus-del-norte

## Contenido

1. [Modelo de datos (JDL-Studio)](#modelo-de-datos-jdl-studio)
2. [Requisitos](#requisitos)
3. [Cómo ejecutarlo en Windows (PowerShell)](#cómo-ejecutarlo-en-windows-powershell)
4. [Cómo ejecutarlo en Linux, macOS o WSL (bash)](#cómo-ejecutarlo-en-linux-macos-o-wsl-bash)
5. [Direcciones](#direcciones)
6. [Credenciales](#credenciales)
7. [Datos de ejemplo](#datos-de-ejemplo)
8. [Escenarios para probar](#escenarios-para-probar)
9. [Problemas frecuentes](#problemas-frecuentes)

## Modelo de datos (JDL-Studio)

El modelo está en [`citasync.jdl`](citasync.jdl), en esta misma carpeta: la configuración de la aplicación JHipster (puerto 9999), 17 entidades y 10 enumeraciones. Para ver el diagrama, abrir https://start.jhipster.tech/jdl-studio/ y pegar el contenido del archivo.

El backend se generó con `jhipster jdl citasync.jdl` desde esta carpeta.

## Requisitos

| Programa | Versión | Cómo comprobarlo |
| -------- | ------- | ---------------- |
| Java JDK | 21      | `java -version`  |

No hace falta instalar Maven (el proyecto trae `mvnw`, que lo descarga solo) ni ninguna base de datos (H2 viene dentro de JHipster).

**Fíjese en qué terminal está**, porque los comandos de una no funcionan en la otra: si el prompt se ve como `PS C:\Users\nombre>` es PowerShell de Windows; si se ve como `usuario@PC:~$` es bash (Linux, macOS o WSL). Java debe estar instalado en el mismo sistema donde se ejecuta JHipster.

## Cómo ejecutarlo en Windows (PowerShell)

**1. Comprobar Java**

```powershell
java -version        # debe decir 21
```

Si `java` no se reconoce, instalar el JDK 21 y abrir una ventana nueva de PowerShell:

```powershell
winget install EclipseAdoptium.Temurin.21.JDK
```

**2. Levantar el backend** (desde la carpeta `backend` descomprimida; la terminal se deja abierta)

```powershell
cd backend
.\mvnw.cmd
```

La primera vez Maven descarga las dependencias (varios minutos). Está listo cuando aparece:

```text
Application 'citasync' is running! Access URLs:
	Local: 		http://localhost:9999/
```

En ese momento Liquibase ya creó la base con los datos de ejemplo.

**3. Detenerlo:** `Ctrl + C`.

**Volver a los datos iniciales** (con JHipster detenido, desde la carpeta `backend`):

```powershell
Remove-Item -Recurse -Force h2db
```

Al volver a ejecutar `.\mvnw.cmd` la base se crea de nuevo con los datos de ejemplo.

## Cómo ejecutarlo en Linux, macOS o WSL (bash)

**1. Comprobar Java**

```bash
java -version        # debe decir 21
```

Si falta, instalar el JDK 21: `sudo apt install openjdk-21-jdk` en Ubuntu o `brew install openjdk@21` en macOS.

**2. Levantar el backend** (desde la carpeta `backend` descomprimida; la terminal se deja abierta)

```bash
cd backend
chmod +x mvnw        # solo la primera vez, si aparece "Permission denied"
./mvnw
```

Está listo cuando aparece `Application 'citasync' is running!` con `Local: http://localhost:9999/`.

**3. Detenerlo:** `Ctrl + C`.

**Volver a los datos iniciales** (con JHipster detenido, desde la carpeta `backend`):

```bash
rm -rf h2db
```

## Direcciones

| Recurso    | URL                                         | Para qué                                                  |
| ---------- | ------------------------------------------- | --------------------------------------------------------- |
| API REST   | http://localhost:9999/api                   | La usan la interfaz Blazor y Postman                      |
| Swagger UI | http://localhost:9999/swagger-ui/index.html | Probar la API; botón **Authorize** con el token del login |
| Consola H2 | http://localhost:9999/h2-console            | Ver las tablas y los datos                                |

## Credenciales

### Usuarios de la aplicación

**Contraseña de todos los usuarios: `CitaSync2026`**

| Usuario      | Contraseña     | Rol           | Persona                                             | Estado          | Qué puede hacer                                                                   |
| ------------ | -------------- | ------------- | --------------------------------------------------- | --------------- | --------------------------------------------------------------------------------- |
| `admin`      | `CitaSync2026` | Administrador | Pedro Ramírez Soto                                  | Activo          | Usuarios, médicos, horarios, catálogos, reportes y el CRUD `/api/admin`           |
| `recepcion`  | `CitaSync2026` | Recepcionista | María Torres Vega                                   | Activo          | Pacientes y citas: reservar, confirmar, registrar llegada, cancelar               |
| `lvargas`    | `CitaSync2026` | Recepcionista | Lucía Vargas Soto                                   | Activo          | Igual que `recepcion` (segundo turno)                                             |
| `enfermeria` | `CitaSync2026` | Enfermera     | Elena Flores Ríos                                   | Activo          | Triaje                                                                            |
| `rhuanca`    | `CitaSync2026` | Enfermera     | Rosa Huanca Flores                                  | Activo          | Triaje                                                                            |
| `cmendoza`   | `CitaSync2026` | Médico        | Carla Mendoza Ruiz (Cardiología)                    | Activo          | Atención, diagnósticos y receta de **sus** citas                                  |
| `jsalazar`   | `CitaSync2026` | Médico        | Jorge Salazar Quispe (Pediatría)                    | Activo          | Atención de sus citas                                                             |
| `atorres`    | `CitaSync2026` | Médico        | Ana Torres Vidal (Traumatología y Medicina General) | Activo          | Atención de sus citas                                                             |
| `pgomez`     | `CitaSync2026` | Médico        | Patricia Gómez Herrera (Ginecología)                | Activo          | Atención de sus citas                                                             |
| `mcastillo`  | `CitaSync2026` | Médico        | Miguel Ángel Castillo Rojas (Medicina General)      | Activo          | Atención de sus citas                                                             |
| `caja`       | `CitaSync2026` | Cajero        | Julio Palacios Ñique                                | Activo          | Pagos, anulaciones y reembolsos                                                   |
| `mrojas`     | `CitaSync2026` | Cajero        | Marco Rojas Díaz                                    | **Desactivado** | No puede iniciar sesión: "El usuario está desactivado"                            |
| `kleon`      | `CitaSync2026` | Recepcionista | Karina León Paz                                     | **Bloqueado**   | Tres intentos fallidos: bloqueada hasta mañana a las 23:59. `admin` la desbloquea |

### Consola H2 (base de datos)

Con JHipster encendido, abrir http://localhost:9999/h2-console y llenar así:

| Campo          | Valor                                                    |
| -------------- | -------------------------------------------------------- |
| Saved Settings | `CitaSync - base H2 de JHipster` (ya viene seleccionado) |
| JDBC URL       | `jdbc:h2:file:./h2db/citasync`                           |
| User Name      | `citasync`                                               |
| Password       | _(vacío)_                                                |

Pulsar **Connect**. A la izquierda aparecen las 17 tablas; al hacer clic en una (por ejemplo `CITA_MEDICA`) se escribe su `SELECT` y con **Run** se ven los datos. Por ejemplo:

```sql
SELECT codigo_cita, estado, usuario_creacion, usuario_actualizacion FROM cita_medica ORDER BY id;
```

En la base los estados se guardan en mayúsculas (`EN_TRIAJE`); la API los devuelve como los ve la interfaz (`EnTriaje`). Las fechas se guardan en UTC y la API las muestra en hora de Lima.

### Token para Swagger

Abrir http://localhost:9999/swagger-ui/index.html, ejecutar `POST /api/auth/login` con:

```json
{ "username": "admin", "contrasena": "CitaSync2026" }
```

Copiar el `token` de la respuesta, pulsar **Authorize** y pegarlo. Desde ahí se puede probar cualquier endpoint con los permisos de ese rol.

### Con cURL (bash)

```bash
TOKEN=$(curl -s -X POST http://localhost:9999/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"recepcion","contrasena":"CitaSync2026"}' | jq -r .data.token)

curl http://localhost:9999/api/citas/2/historial -H "Authorization: Bearer $TOKEN"
```

### Con PowerShell

```powershell
$login = Invoke-RestMethod -Method Post -Uri http://localhost:9999/api/auth/login `
  -ContentType "application/json" -Body '{"username":"recepcion","contrasena":"CitaSync2026"}'
$headers = @{ Authorization = "Bearer " + $login.data.token }

Invoke-RestMethod -Uri http://localhost:9999/api/citas/2/historial -Headers $headers
```

## Datos de ejemplo

Liquibase carga estos datos la primera vez que arranca JHipster. Están en [`src/main/resources/config/liquibase/fake-data`](src/main/resources/config/liquibase/fake-data) (un CSV por tabla).

Las fechas de las citas son relativas al día en que se crea la base: las atendidas están en la **semana pasada**, las que se están atendiendo son de **hoy** y las pendientes, de la **próxima semana**. Así siempre hay citas pasadas, en curso y futuras, sin importar cuándo se levante el proyecto.

### Resumen

| Tabla                  | Registros | Situaciones que cubre                                                    |
| ---------------------- | :-------: | ------------------------------------------------------------------------ |
| `rol`                  |     5     | Los cinco roles del sistema                                              |
| `usuario`              |    13     | Activos, uno desactivado y uno bloqueado                                 |
| `persona`              |    25     | DNI, carnet de extranjería y pasaporte; personal que también es paciente |
| `paciente`             |    12     | Con y sin seguro, con alergias, un niño, extranjeros y uno dado de baja  |
| `medico`               |     6     | Con una y dos especialidades; uno dado de baja                           |
| `especialidad`         |     6     | Una dada de baja                                                         |
| `medico_especialidad`  |     8     | Vínculos activos e inactivos                                             |
| `horario_medico`       |    30     | Turnos de mañana y tarde, sábados y bloques desactivados                 |
| `aseguradora`          |     5     | Una dada de baja                                                         |
| `cie10`                |    18     | Uno dado de baja                                                         |
| `cita_medica`          |    17     | Los 7 estados del flujo                                                  |
| `historial_cita`       |    52     | Cada cambio de estado con su usuario                                     |
| `triaje`               |     7     | Prioridades Baja, Media y Alta                                           |
| `atencion_medica`      |     6     | Completadas, una suspendida y una en curso                               |
| `atencion_diagnostico` |     6     | Principal y secundario                                                   |
| `receta_detalle`       |     5     | Una o dos medicinas por atención                                         |
| `pago_transaccion`     |     6     | Boleta, factura, anulado con reemplazo y reembolsado                     |

### Especialidades

| Id  | Especialidad     |    Tarifa | Estado           | Médicos                           |
| :-: | ---------------- | --------: | ---------------- | --------------------------------- |
|  1  | Cardiología      | S/ 120.00 | Activa           | Carla Mendoza                     |
|  2  | Pediatría        |  S/ 90.00 | Activa           | Jorge Salazar                     |
|  3  | Traumatología    | S/ 110.00 | Activa           | Ana Torres                        |
|  4  | Medicina General |  S/ 60.00 | Activa           | Ana Torres, Miguel Ángel Castillo |
|  5  | Ginecología      | S/ 100.00 | Activa           | Patricia Gómez                    |
|  6  | Oftalmología     |  S/ 95.00 | **Dada de baja** | Hugo Ramírez (dado de baja)       |

### Médicos y horarios

| Id  | Médico                      | Colegiatura | RNE       | Especialidades                           | Horario (consultorio)                                                             | Usuario                   |
| :-: | --------------------------- | ----------- | --------- | ---------------------------------------- | --------------------------------------------------------------------------------- | ------------------------- |
|  1  | Carla Mendoza Ruiz          | CMP-45871   | RNE-11223 | Cardiología                              | Lun a Sáb 08:00-14:00, citas de 30 min (201)                                      | `cmendoza`                |
|  2  | Jorge Salazar Quispe        | CMP-56210   | RNE-33445 | Pediatría                                | Lun a Sáb 08:00-14:00, citas de 20 min (105); domingo 09:00-12:00 **desactivado** | `jsalazar`                |
|  3  | Ana Torres Vidal            | CMP-67890   | RNE-55667 | Traumatología, Medicina General          | Lun a Vie 14:00-20:00, citas de 30 min (310)                                      | `atorres`                 |
|  4  | Patricia Gómez Herrera      | CMP-71234   | RNE-22110 | Ginecología                              | Lun, Mié y Vie 09:00-13:00; Mar y Jue 15:00-19:00, citas de 30 min (205)          | `pgomez`                  |
|  5  | Miguel Ángel Castillo Rojas | CMP-72345   | (sin RNE) | Medicina General (Pediatría desactivada) | Lun a Vie 07:00-13:00 y Sáb 08:00-12:00, citas de 15 min (102)                    | `mcastillo`               |
|  6  | Hugo Ramírez Paz            | CMP-38810   | RNE-09876 | Oftalmología                             | Lun 08:00-12:00 **desactivado**                                                   | Dado de baja, sin usuario |

### Pacientes

| Id  | Código        | Documento                       | Paciente                      | Nacimiento | Seguro y póliza             | Alergias   | Estado                               |
| :-: | ------------- | ------------------------------- | ----------------------------- | ---------- | --------------------------- | ---------- | ------------------------------------ |
|  1  | PAC-2026-0001 | DNI 40000001                    | Juan Carlos Pérez Rojas       | 10/05/1975 | Particular                  | -          | Activo                               |
|  2  | PAC-2026-0002 | DNI 40000002                    | María Elena Flores Díaz       | 21/09/1988 | Pacífico Seguros · POL-7788 | Penicilina | Activo                               |
|  3  | PAC-2026-0003 | DNI 40000004                    | Luis Alberto Huamán Cárdenas  | 11/02/1958 | Rímac Seguros · RIM-55120   | -          | Activo (adulto mayor)                |
|  4  | PAC-2026-0004 | DNI 40000005                    | Sofía Valentina Paredes Ríos  | 03/08/2019 | Sanitas Perú · SAN-2201     | Ibuprofeno | Activo (niña)                        |
|  5  | PAC-2026-0005 | DNI 40000006                    | Carmen Rosa Gutiérrez Salas   | 27/10/1969 | La Positiva · POS-88021     | -          | Activo                               |
|  6  | PAC-2026-0006 | DNI 40000007                    | Diego Fernando Chávez Muñoz   | 30/03/1996 | Particular                  | Mariscos   | Activo                               |
|  7  | PAC-2026-0007 | DNI 40000008                    | Valeria Alejandra Ramos Cueva | 12/12/1993 | Particular                  | -          | Activo                               |
|  8  | PAC-2026-0008 | Carnet de extranjería 001234567 | Andrés Felipe Morales Gil     | 07/07/1987 | Pacífico Seguros · POL-9910 | -          | Activo (extranjero)                  |
|  9  | PAC-2026-0009 | Pasaporte P12345678             | Emily Johnson                 | 25/04/1991 | Particular                  | Látex      | Activo (extranjera)                  |
| 10  | PAC-2026-0010 | DNI 40000011                    | Ricardo Salinas Vera          | 08/08/1980 | Particular                  | -          | **Dado de baja**                     |
| 11  | PAC-2026-0011 | DNI 40000012                    | Gabriela Soto Medina          | 19/06/2001 | Rímac Seguros · RIM-60233   | -          | Activo                               |
| 12  | PAC-2026-0012 | DNI 44567890                    | Julio Palacios Ñique          | 15/01/1990 | Particular                  | -          | Activo (también es el cajero `caja`) |

### Citas

| Código        | Cuándo                         | Paciente                | Médico · Especialidad                    | Estado          | Qué tiene registrado                                                                                              |
| ------------- | ------------------------------ | ----------------------- | ---------------------------------------- | --------------- | ----------------------------------------------------------------------------------------------------------------- |
| CJN-2026-0001 | Próximo día de atención, 10:30 | Juan Carlos Pérez       | Carla Mendoza · Cardiología              | **Confirmada**  | Cita que recorre la colección de Postman de punta a punta                                                         |
| CJN-2026-0002 | Lunes pasado, 09:00            | Luis Alberto Huamán     | Carla Mendoza · Cardiología              | **Finalizada**  | Triaje (Alta, PA 150/95), atención completada, I10 principal + R07.4, receta de 2 medicinas, pago Yape con boleta |
| CJN-2026-0003 | Martes pasado, 10:00           | Sofía Valentina Paredes | Jorge Salazar · Pediatría                | **Finalizada**  | Triaje (Baja, 38.2 °C), atención, J06.9, receta, pago en efectivo con boleta                                      |
| CJN-2026-0004 | Miércoles pasado, 15:00        | Carmen Rosa Gutiérrez   | Ana Torres · Traumatología               | **Finalizada**  | Triaje (Media), atención, S93.4 esguince, receta, pago con tarjeta y **factura** (RUC 20601234567)                |
| CJN-2026-0005 | Jueves pasado, 08:00           | Diego Fernando Chávez   | Miguel Ángel Castillo · Medicina General | **Finalizada**  | Atención con A09, receta; pago de S/ 6.00 **anulado** por monto mal digitado y nuevo pago Plin de S/ 60.00        |
| CJN-2026-0006 | Viernes pasado, 10:00          | Valeria Alejandra Ramos | Patricia Gómez · Ginecología             | **Finalizada**  | Triaje (Alta, 39.1 °C), atención **suspendida** y derivada a emergencia, pago **reembolsado**                     |
| CJN-2026-0007 | Lunes pasado, 11:00            | Juan Carlos Pérez       | Miguel Ángel Castillo · Medicina General | **No asistió**  | Confirmada y luego marcada como no asistió                                                                        |
| CJN-2026-0008 | Martes pasado, 12:00           | Andrés Felipe Morales   | Carla Mendoza · Cardiología              | **Cancelada**   | Cancelada después de confirmar: "Paciente viajó fuera de Lima"                                                    |
| CJN-2026-0009 | Miércoles pasado, 09:30        | María Elena Flores      | Patricia Gómez · Ginecología             | **Cancelada**   | Cancelada sin confirmar: "No respondió a la confirmación"                                                         |
| CJN-2026-0010 | Hoy, 08:00                     | Emily Johnson           | Carla Mendoza · Cardiología              | **En triaje**   | Llegó y tiene triaje (Media): espera que la médica inicie la atención                                             |
| CJN-2026-0011 | Hoy, 07:30                     | Julio Palacios          | Miguel Ángel Castillo · Medicina General | **En atención** | Triaje y atención en curso con J06.9: falta receta y completarla                                                  |
| CJN-2026-0012 | Hoy, 08:30                     | Gabriela Soto           | Carla Mendoza · Cardiología              | **Confirmada**  | Llegó: espera el triaje                                                                                           |
| CJN-2026-0013 | Próximo lunes, 09:00           | Sofía Valentina Paredes | Jorge Salazar · Pediatría                | **Confirmada**  | Control pediátrico                                                                                                |
| CJN-2026-0014 | Próximo martes, 15:30          | Diego Fernando Chávez   | Ana Torres · Traumatología               | **Solicitada**  | Falta confirmar                                                                                                   |
| CJN-2026-0015 | Próximo jueves, 16:00          | Carmen Rosa Gutiérrez   | Patricia Gómez · Ginecología             | **Solicitada**  | Falta confirmar                                                                                                   |
| CJN-2026-0016 | Próximo viernes, 08:15         | Valeria Alejandra Ramos | Miguel Ángel Castillo · Medicina General | **Confirmada**  | Control después de la derivación a emergencia                                                                     |
| CJN-2026-0017 | Próximo miércoles, 09:00       | Luis Alberto Huamán     | Carla Mendoza · Cardiología              | **Confirmada**  | Control de presión a las dos semanas                                                                              |

### Pagos

| Transacción | Cita          |     Monto | Método              | Comprobante                                       | Estado          | Motivo              |
| ----------- | ------------- | --------: | ------------------- | ------------------------------------------------- | --------------- | ------------------- |
| TXN-…-00001 | CJN-2026-0002 | S/ 120.00 | Yape (op. 11223344) | Boleta B001-000001                                | Pagado          | -                   |
| TXN-…-00002 | CJN-2026-0003 |  S/ 90.00 | Efectivo            | Boleta B001-000002                                | Pagado          | -                   |
| TXN-…-00003 | CJN-2026-0004 | S/ 110.00 | Tarjeta (op. 4455)  | Factura F001-000001, Inversiones Gutiérrez S.A.C. | Pagado          | -                   |
| TXN-…-00004 | CJN-2026-0005 |   S/ 6.00 | Efectivo            | Boleta B001-000003                                | **Anulado**     | Monto mal digitado  |
| TXN-…-00005 | CJN-2026-0005 |  S/ 60.00 | Plin (op. 77889900) | Boleta B001-000004                                | Pagado          | -                   |
| TXN-…-00006 | CJN-2026-0006 | S/ 100.00 | Tarjeta (op. 5566)  | Boleta B001-000005                                | **Reembolsado** | Atención suspendida |

El código de transacción lleva la fecha del pago: `TXN-yyyyMMdd-NNNNN`.

### Catálogos

Aseguradoras: Rímac Seguros, Pacífico Seguros, Sanitas Perú, La Positiva Seguros y Oncosalud (**dada de baja**).

Diagnósticos CIE-10:

| Código | Descripción                                          | Código | Descripción                                             |
| ------ | ---------------------------------------------------- | ------ | ------------------------------------------------------- |
| I10    | Hipertensión esencial (primaria)                     | A09    | Diarrea y gastroenteritis de presunto origen infeccioso |
| R07.4  | Dolor en el pecho, no especificado                   | S93.4  | Esguince y torcedura del tobillo                        |
| I20.9  | Angina de pecho, no especificada                     | M17.9  | Gonartrosis, no especificada                            |
| J06.9  | Infección aguda de las vías respiratorias superiores | Z00.0  | Examen médico general                                   |
| E11.9  | Diabetes mellitus tipo 2 sin complicaciones          | J45.9  | Asma, no especificada                                   |
| K29.7  | Gastritis, no especificada                           | H10.9  | Conjuntivitis, no especificada                          |
| M54.5  | Lumbago no especificado                              | N94.6  | Dismenorrea, no especificada                            |
| R51    | Cefalea                                              | B34.9  | Infección viral, no especificada (**dado de baja**)     |
| J18.9  | Neumonía, no especificada                            | N39.0  | Infección de vías urinarias                             |

## Escenarios para probar

Se pueden hacer desde Swagger, con cURL o desde la interfaz Blazor (http://localhost:5080). La contraseña siempre es `CitaSync2026`. Conviene hacerlos con la base recién creada (ver "Volver a los datos iniciales").

|  #  | Iniciar sesión como | Qué hacer                                                                              | Resultado esperado                                                                         |
| :-: | ------------------- | -------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------ |
|  1  | `recepcion`         | Registrar un paciente nuevo con DNI 40000020                                           | Se crea con el siguiente código `PAC-…` y la auditoría dice `recepcion`                    |
|  2  | `recepcion`         | Registrar un paciente con DNI 40000001                                                 | Rechazado (409): ese documento ya es paciente                                              |
|  3  | `recepcion`         | Reservar una cita con Carla Mendoza para un día hábil de la próxima semana a las 11:00 | Se crea en estado Solicitada con la tarifa de Cardiología                                  |
|  4  | `recepcion`         | Reservar con Jorge Salazar un domingo                                                  | Rechazado (422): su horario del domingo está desactivado                                   |
|  5  | `recepcion`         | Reservar con Carla Mendoza a la misma hora que otra cita suya                          | Rechazado (409): posible overbooking                                                       |
|  6  | `recepcion`         | Reservar con el médico Hugo Ramírez o para el paciente PAC-2026-0010                   | Rechazado (422): están dados de baja                                                       |
|  7  | `recepcion`         | Confirmar la cita CJN-2026-0014 y cancelar la CJN-2026-0015 con un motivo              | Pasan a Confirmada y Cancelada; el historial guarda cada cambio                            |
|  8  | `enfermeria`        | Registrar el triaje de la cita CJN-2026-0012 (la paciente ya llegó)                    | La cita pasa a En triaje                                                                   |
|  9  | `cmendoza`          | Iniciar la atención de la cita CJN-2026-0010, agregar un diagnóstico y completarla     | La cita pasa a En atención y luego a Finalizada                                            |
| 10  | `jsalazar`          | Intentar registrar la atención de la cita CJN-2026-0010                                | Rechazado (403): solo el médico asignado puede atenderla; puede verla, pero no modificarla |
| 11  | `mcastillo`         | En la cita CJN-2026-0011 agregar una receta y completar la atención                    | La cita queda Finalizada                                                                   |
| 12  | `caja`              | Cobrar la cita CJN-2026-0011 con factura y sin RUC                                     | Rechazado (400): la factura exige RUC y razón social                                       |
| 13  | `caja`              | Cobrar la cita CJN-2026-0008                                                           | Rechazado (422): está cancelada                                                            |
| 14  | `caja`              | Cobrar dos veces la cita CJN-2026-0002                                                 | Rechazado (409): ya tiene un pago vigente                                                  |
| 15  | `mrojas`            | Iniciar sesión                                                                         | Rechazado (401): usuario desactivado                                                       |
| 16  | `kleon`             | Iniciar sesión                                                                         | Rechazado (401): bloqueada; luego `admin` usa "desbloquear" y ya puede entrar              |
| 17  | `recepcion`         | Iniciar sesión con una contraseña incorrecta tres veces                                | Al tercer intento la cuenta queda bloqueada 15 minutos                                     |
| 18  | `recepcion`         | Registrar una especialidad                                                             | Rechazado (403): "Roles permitidos: Administrador"                                         |
| 19  | `admin`             | Ver el reporte de citas e ingresos por médico                                          | Una fila por médico activo con totales y lo recaudado                                      |
| 20  | `admin`             | Consultar `/api/admin/cita-medicas` en Swagger                                         | El CRUD generado por JHipster con todas las citas                                          |

## Problemas frecuentes

| Problema                                                         | Solución                                                                                                 |
| ---------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------- |
| `java` no se reconoce, `JAVA_HOME` no definido o versión antigua | Instalar el JDK 21 y abrir una terminal nueva                                                            |
| En bash, `.\mvnw.cmd` da "command not found"                     | En bash se escribe `./mvnw`; `.\mvnw.cmd` es solo para PowerShell                                        |
| `./mvnw`: "Permission denied"                                    | `chmod +x mvnw` una vez                                                                                  |
| El puerto 9999 está ocupado                                      | Cerrar el programa que lo usa o cambiar `server.port` en `src/main/resources/config/application-dev.yml` |
| "Validation Failed: checksum" de Liquibase                       | Se cambió un changelog o un CSV después de crear la base; borrar `h2db`                                  |
| La cita CJN-2026-0001 dice "fecha debe ser futura"               | La base se creó hace días; borrar `h2db` para que las fechas se acomoden de nuevo                        |
| Un escenario da 409 al repetirlo                                 | Ya se hizo antes; borrar `h2db` y volver a levantar                                                      |
