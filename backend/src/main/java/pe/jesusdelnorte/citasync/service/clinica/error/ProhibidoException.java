package pe.jesusdelnorte.citasync.service.clinica.error;

/**
 * El usuario tiene sesión pero no puede operar sobre ese registro (403).
 */
public class ProhibidoException extends ClinicaException {

    public ProhibidoException(String message) {
        super(message);
    }
}
