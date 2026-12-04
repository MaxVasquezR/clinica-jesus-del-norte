package pe.jesusdelnorte.citasync.web.rest.clinica;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * Envoltorio estándar de las respuestas de la API de la clínica: success coincide con el código HTTP.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(boolean success, String message, T data, List<String> errors) {
    public static <T> ApiResponse<T> ok(T data) {
        return ok(data, "Operación exitosa");
    }

    public static <T> ApiResponse<T> ok(T data, String message) {
        return new ApiResponse<>(true, message, data, null);
    }

    public static ApiResponse<Void> fallo(String message) {
        return new ApiResponse<>(false, message, null, null);
    }

    public static ApiResponse<Void> fallo(String message, List<String> errors) {
        return new ApiResponse<>(false, message, null, errors);
    }
}
