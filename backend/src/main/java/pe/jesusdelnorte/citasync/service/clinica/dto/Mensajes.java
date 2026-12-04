package pe.jesusdelnorte.citasync.service.clinica.dto;

/**
 * Mensajes de validación compartidos por los DTO. %s es el nombre del campo (Nombres, HoraInicio...);
 * {min} y {max} los completa Bean Validation con los límites de la anotación.
 */
public final class Mensajes {

    public static final String OBLIGATORIO = "El campo %s es obligatorio.";
    public static final String LONGITUD_MAXIMA = "El campo %s admite como máximo {max} caracteres.";
    public static final String LONGITUD_RANGO = "El campo %s debe tener entre {min} y {max} caracteres.";
    public static final String CORREO = "El campo %s no contiene un correo electrónico válido.";
    public static final String HORA = "El campo %s debe tener el formato HH:mm (00:00 a 23:59).";
    public static final String TELEFONO = "El campo %s solo admite de 7 a 15 dígitos, con + inicial opcional.";

    /** HH:mm de 00:00 a 23:59. */
    public static final String PATRON_HORA = "^([01][0-9]|2[0-3]):[0-5][0-9]$";

    private Mensajes() {}
}
