package pe.jesusdelnorte.citasync.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class MedicoEspecialidadTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static MedicoEspecialidad getMedicoEspecialidadSample1() {
        return new MedicoEspecialidad().id(1L).usuarioCreacion("usuarioCreacion1").usuarioActualizacion("usuarioActualizacion1");
    }

    public static MedicoEspecialidad getMedicoEspecialidadSample2() {
        return new MedicoEspecialidad().id(2L).usuarioCreacion("usuarioCreacion2").usuarioActualizacion("usuarioActualizacion2");
    }

    public static MedicoEspecialidad getMedicoEspecialidadRandomSampleGenerator() {
        return new MedicoEspecialidad()
            .id(longCount.incrementAndGet())
            .usuarioCreacion(UUID.randomUUID().toString())
            .usuarioActualizacion(UUID.randomUUID().toString());
    }
}
