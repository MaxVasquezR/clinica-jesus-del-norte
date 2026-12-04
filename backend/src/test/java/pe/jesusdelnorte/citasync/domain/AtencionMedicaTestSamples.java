package pe.jesusdelnorte.citasync.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AtencionMedicaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static AtencionMedica getAtencionMedicaSample1() {
        return new AtencionMedica()
            .id(1L)
            .evolucion("evolucion1")
            .tratamiento("tratamiento1")
            .usuarioCreacion("usuarioCreacion1")
            .usuarioActualizacion("usuarioActualizacion1");
    }

    public static AtencionMedica getAtencionMedicaSample2() {
        return new AtencionMedica()
            .id(2L)
            .evolucion("evolucion2")
            .tratamiento("tratamiento2")
            .usuarioCreacion("usuarioCreacion2")
            .usuarioActualizacion("usuarioActualizacion2");
    }

    public static AtencionMedica getAtencionMedicaRandomSampleGenerator() {
        return new AtencionMedica()
            .id(longCount.incrementAndGet())
            .evolucion(UUID.randomUUID().toString())
            .tratamiento(UUID.randomUUID().toString())
            .usuarioCreacion(UUID.randomUUID().toString())
            .usuarioActualizacion(UUID.randomUUID().toString());
    }
}
