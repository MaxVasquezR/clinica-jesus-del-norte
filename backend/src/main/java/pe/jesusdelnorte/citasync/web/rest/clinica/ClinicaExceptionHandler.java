package pe.jesusdelnorte.citasync.web.rest.clinica;

import java.sql.SQLException;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import pe.jesusdelnorte.citasync.service.clinica.error.ClinicaException;
import pe.jesusdelnorte.citasync.service.clinica.error.ConflictoException;
import pe.jesusdelnorte.citasync.service.clinica.error.NoAutorizadoException;
import pe.jesusdelnorte.citasync.service.clinica.error.NoEncontradoException;
import pe.jesusdelnorte.citasync.service.clinica.error.ProhibidoException;
import pe.jesusdelnorte.citasync.service.clinica.error.ReglaNegocioException;
import tools.jackson.core.JacksonException;

/**
 * Manejo centralizado de errores de la API de la clínica: toda respuesta de error tiene la forma
 * { success: false, message, errors? }. La API CRUD generada (/api/admin) sigue con el formato de JHipster.
 */
@RestControllerAdvice(basePackageClasses = ApiResponse.class)
@Order(Ordered.HIGHEST_PRECEDENCE)
public class ClinicaExceptionHandler {

    private static final Logger LOG = LoggerFactory.getLogger(ClinicaExceptionHandler.class);

    private static final String DATOS_INVALIDOS = "Error de validación de datos de entrada.";
    private static final String CUERPO_INVALIDO = "El cuerpo de la solicitud es obligatorio y debe ser un JSON válido.";

    @ExceptionHandler(ClinicaException.class)
    public ResponseEntity<ApiResponse<Void>> regla(ClinicaException ex) {
        HttpStatus status = switch (ex) {
            case NoEncontradoException e -> HttpStatus.NOT_FOUND;
            case ConflictoException e -> HttpStatus.CONFLICT;
            case ReglaNegocioException e -> HttpStatus.UNPROCESSABLE_CONTENT;
            case NoAutorizadoException e -> HttpStatus.UNAUTHORIZED;
            case ProhibidoException e -> HttpStatus.FORBIDDEN;
            default -> HttpStatus.BAD_REQUEST;
        };
        return error(status, ex.getMessage(), null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> validacion(MethodArgumentNotValidException ex) {
        List<String> errores = ex
            .getBindingResult()
            .getAllErrors()
            .stream()
            .map(error -> mensaje(error.getDefaultMessage(), error instanceof FieldError campo ? campo.getField() : error.getObjectName()))
            .distinct()
            .toList();
        return error(HttpStatus.BAD_REQUEST, DATOS_INVALIDOS, errores.isEmpty() ? List.of(CUERPO_INVALIDO) : errores);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Void>> cuerpoIlegible(HttpMessageNotReadableException ex) {
        String campo = ex.getMostSpecificCause() instanceof JacksonException jackson ? ruta(jackson) : "";
        String detalle = campo.isEmpty() ? CUERPO_INVALIDO : "El valor del campo " + campo + " no es válido.";
        return error(HttpStatus.BAD_REQUEST, DATOS_INVALIDOS, List.of(detalle));
    }

    // Un id que no es número en la ruta no existe (404); un filtro mal escrito es un error de datos (400).
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ApiResponse<Void>> tipoInvalido(MethodArgumentTypeMismatchException ex) {
        if (ex.getParameter().hasParameterAnnotation(PathVariable.class)) {
            return error(HttpStatus.NOT_FOUND, "El recurso solicitado no existe.", null);
        }
        return error(
            HttpStatus.BAD_REQUEST,
            DATOS_INVALIDOS,
            List.of("El valor '" + ex.getValue() + "' no es válido para " + ex.getName() + ".")
        );
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ApiResponse<Void>> parametroFaltante(MissingServletRequestParameterException ex) {
        return error(HttpStatus.BAD_REQUEST, DATOS_INVALIDOS, List.of("El campo " + ex.getParameterName() + " es obligatorio."));
    }

    // Último resguardo si dos solicitudes chocan con una restricción UNIQUE de la base.
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Void>> integridad(DataIntegrityViolationException ex) {
        boolean duplicado = ex.getMostSpecificCause() instanceof SQLException sql && "23505".equals(sql.getSQLState());
        String mensaje = duplicado
            ? "Ya existe un registro con el mismo código, documento, colegiatura o nombre."
            : "El registro entra en conflicto con datos que ya existen en la base.";
        LOG.warn("Restricción de la base: {}", ex.getMostSpecificCause().getMessage());
        return error(HttpStatus.CONFLICT, mensaje, null);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> inesperado(Exception ex) {
        LOG.error("Error no controlado en la API de la clínica", ex);
        return error(HttpStatus.INTERNAL_SERVER_ERROR, "Ocurrió un error interno en el servidor.", null);
    }

    private static ResponseEntity<ApiResponse<Void>> error(HttpStatus status, String mensaje, List<String> errores) {
        if (status.is4xxClientError()) {
            LOG.debug("Solicitud rechazada ({}): {} {}", status.value(), mensaje, errores == null ? "" : errores);
        }
        return ResponseEntity.status(status).body(ApiResponse.fallo(mensaje, errores));
    }

    /** Los mensajes llevan %s donde va el campo: persona.nombres -> Nombres. */
    private static String mensaje(String plantilla, String campo) {
        if (plantilla == null || !plantilla.contains("%s")) {
            return Objects.requireNonNullElse(plantilla, "El valor del campo " + campo + " no es válido.");
        }
        String nombre = campo.substring(campo.lastIndexOf('.') + 1);
        return plantilla.formatted(nombre.isEmpty() ? campo : Character.toUpperCase(nombre.charAt(0)) + nombre.substring(1));
    }

    private static String ruta(JacksonException ex) {
        return ex
            .getPath()
            .stream()
            .map(paso -> paso.getPropertyName() != null ? paso.getPropertyName() : String.valueOf(paso.getIndex()))
            .collect(Collectors.joining("."));
    }
}
