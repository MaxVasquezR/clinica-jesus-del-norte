package pe.jesusdelnorte.citasync.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class RecetaDetalleTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static RecetaDetalle getRecetaDetalleSample1() {
        return new RecetaDetalle()
            .id(1L)
            .medicamento("medicamento1")
            .dosis("dosis1")
            .frecuencia("frecuencia1")
            .duracionDias(1)
            .indicaciones("indicaciones1")
            .usuarioCreacion("usuarioCreacion1")
            .usuarioActualizacion("usuarioActualizacion1");
    }

    public static RecetaDetalle getRecetaDetalleSample2() {
        return new RecetaDetalle()
            .id(2L)
            .medicamento("medicamento2")
            .dosis("dosis2")
            .frecuencia("frecuencia2")
            .duracionDias(2)
            .indicaciones("indicaciones2")
            .usuarioCreacion("usuarioCreacion2")
            .usuarioActualizacion("usuarioActualizacion2");
    }

    public static RecetaDetalle getRecetaDetalleRandomSampleGenerator() {
        return new RecetaDetalle()
            .id(longCount.incrementAndGet())
            .medicamento(UUID.randomUUID().toString())
            .dosis(UUID.randomUUID().toString())
            .frecuencia(UUID.randomUUID().toString())
            .duracionDias(intCount.incrementAndGet())
            .indicaciones(UUID.randomUUID().toString())
            .usuarioCreacion(UUID.randomUUID().toString())
            .usuarioActualizacion(UUID.randomUUID().toString());
    }
}
