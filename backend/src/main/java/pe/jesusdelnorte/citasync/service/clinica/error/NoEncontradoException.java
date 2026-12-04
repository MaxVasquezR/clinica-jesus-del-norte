package pe.jesusdelnorte.citasync.service.clinica.error;

/**
 * El registro pedido no existe (404).
 */
public class NoEncontradoException extends ClinicaException {

    public NoEncontradoException(String message) {
        super(message);
    }
}
