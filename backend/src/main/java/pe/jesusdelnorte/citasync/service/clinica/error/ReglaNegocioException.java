package pe.jesusdelnorte.citasync.service.clinica.error;

/**
 * Los datos son válidos pero la operación no cumple una regla del flujo de la clínica (422).
 */
public class ReglaNegocioException extends ClinicaException {

    public ReglaNegocioException(String message) {
        super(message);
    }
}
