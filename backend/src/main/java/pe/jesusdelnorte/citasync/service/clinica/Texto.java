package pe.jesusdelnorte.citasync.service.clinica;

/**
 * Normalización de textos que llegan de la interfaz.
 */
public final class Texto {

    private Texto() {}

    /** Recorta espacios y convierte el texto vacío en null. */
    public static String limpiar(String valor) {
        return valor == null || valor.isBlank() ? null : valor.trim();
    }
}
