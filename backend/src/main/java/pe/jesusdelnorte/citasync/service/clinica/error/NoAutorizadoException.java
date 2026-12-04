package pe.jesusdelnorte.citasync.service.clinica.error;

/**
 * Credenciales inválidas, usuario bloqueado o refresh token vencido (401).
 */
public class NoAutorizadoException extends ClinicaException {

    public NoAutorizadoException(String message) {
        super(message);
    }
}
