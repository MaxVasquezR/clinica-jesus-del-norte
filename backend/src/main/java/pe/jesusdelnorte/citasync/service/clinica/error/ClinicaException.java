package pe.jesusdelnorte.citasync.service.clinica.error;

/**
 * Error de una regla de la clínica. La API lo devuelve como ApiResponse con success = false;
 * cada subclase define el código HTTP (ver web.rest.clinica.ClinicaExceptionHandler).
 */
public abstract class ClinicaException extends RuntimeException {

    protected ClinicaException(String message) {
        super(message);
    }
}
