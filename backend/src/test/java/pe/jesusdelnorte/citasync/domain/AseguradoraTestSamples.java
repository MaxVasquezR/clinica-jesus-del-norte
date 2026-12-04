package pe.jesusdelnorte.citasync.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AseguradoraTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Aseguradora getAseguradoraSample1() {
        return new Aseguradora().id(1L).nombre("nombre1").usuarioCreacion("usuarioCreacion1").usuarioActualizacion("usuarioActualizacion1");
    }

    public static Aseguradora getAseguradoraSample2() {
        return new Aseguradora().id(2L).nombre("nombre2").usuarioCreacion("usuarioCreacion2").usuarioActualizacion("usuarioActualizacion2");
    }

    public static Aseguradora getAseguradoraRandomSampleGenerator() {
        return new Aseguradora()
            .id(longCount.incrementAndGet())
            .nombre(UUID.randomUUID().toString())
            .usuarioCreacion(UUID.randomUUID().toString())
            .usuarioActualizacion(UUID.randomUUID().toString());
    }
}
