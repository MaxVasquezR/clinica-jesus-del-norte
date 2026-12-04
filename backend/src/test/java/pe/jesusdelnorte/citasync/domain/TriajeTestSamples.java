package pe.jesusdelnorte.citasync.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class TriajeTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static Triaje getTriajeSample1() {
        return new Triaje()
            .id(1L)
            .sintomas("sintomas1")
            .presionArterial("presionArterial1")
            .frecuenciaCardiaca(1)
            .frecuenciaRespiratoria(1)
            .saturacionOxigeno(1)
            .usuarioCreacion("usuarioCreacion1")
            .usuarioActualizacion("usuarioActualizacion1");
    }

    public static Triaje getTriajeSample2() {
        return new Triaje()
            .id(2L)
            .sintomas("sintomas2")
            .presionArterial("presionArterial2")
            .frecuenciaCardiaca(2)
            .frecuenciaRespiratoria(2)
            .saturacionOxigeno(2)
            .usuarioCreacion("usuarioCreacion2")
            .usuarioActualizacion("usuarioActualizacion2");
    }

    public static Triaje getTriajeRandomSampleGenerator() {
        return new Triaje()
            .id(longCount.incrementAndGet())
            .sintomas(UUID.randomUUID().toString())
            .presionArterial(UUID.randomUUID().toString())
            .frecuenciaCardiaca(intCount.incrementAndGet())
            .frecuenciaRespiratoria(intCount.incrementAndGet())
            .saturacionOxigeno(intCount.incrementAndGet())
            .usuarioCreacion(UUID.randomUUID().toString())
            .usuarioActualizacion(UUID.randomUUID().toString());
    }
}
