package pe.jesusdelnorte.citasync.config;

import java.util.Arrays;
import java.util.Locale;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.core.convert.converter.ConverterFactory;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import pe.jesusdelnorte.citasync.web.rest.clinica.FiltroRolInterceptor;

/**
 * Configuración web de la API de la clínica: filtro de roles y lectura de enums en la URL.
 */
@Configuration
public class ClinicaWebConfiguration implements WebMvcConfigurer {

    private final FiltroRolInterceptor filtroRolInterceptor;

    public ClinicaWebConfiguration(FiltroRolInterceptor filtroRolInterceptor) {
        this.filtroRolInterceptor = filtroRolInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(filtroRolInterceptor).addPathPatterns("/api/**");
    }

    /** ?estado=EnTriaje, ?estado=EN_TRIAJE y ?estado=en_triaje son el mismo valor. */
    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverterFactory(new EnumFlexibleConverterFactory());
    }

    @SuppressWarnings({ "rawtypes", "unchecked" })
    private static final class EnumFlexibleConverterFactory implements ConverterFactory<String, Enum> {

        @Override
        public <T extends Enum> Converter<String, T> getConverter(Class<T> tipo) {
            return texto -> {
                String buscado = normalizar(texto);
                if (buscado.isEmpty()) {
                    return null;
                }
                return Arrays.stream(tipo.getEnumConstants())
                    .filter(valor -> normalizar(valor.name()).equals(buscado))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Valor no permitido para " + tipo.getSimpleName() + ": " + texto));
            };
        }

        private static String normalizar(String texto) {
            return texto.trim().replace("_", "").toLowerCase(Locale.ROOT);
        }
    }
}
