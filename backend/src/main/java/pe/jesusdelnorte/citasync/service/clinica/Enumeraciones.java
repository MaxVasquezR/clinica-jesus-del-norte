package pe.jesusdelnorte.citasync.service.clinica;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Nombre de un valor de enumeración tal como lo ve la interfaz (EN_TRIAJE -> EnTriaje), para los mensajes.
 */
public final class Enumeraciones {

    private Enumeraciones() {}

    public static String nombre(Enum<?> valor) {
        try {
            JsonProperty json = valor.getDeclaringClass().getField(valor.name()).getAnnotation(JsonProperty.class);
            return json != null ? json.value() : valor.name();
        } catch (NoSuchFieldException e) {
            return valor.name();
        }
    }
}
