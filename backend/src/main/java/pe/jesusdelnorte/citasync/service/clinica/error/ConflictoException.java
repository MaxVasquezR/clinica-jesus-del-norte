package pe.jesusdelnorte.citasync.service.clinica.error;

/**
 * El registro choca con otro que ya existe: documento, código o cita del mismo médico (409).
 */
public class ConflictoException extends ClinicaException {

    public ConflictoException(String message) {
        super(message);
    }
}
