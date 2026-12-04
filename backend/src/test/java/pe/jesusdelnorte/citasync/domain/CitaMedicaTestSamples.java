package pe.jesusdelnorte.citasync.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class CitaMedicaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static CitaMedica getCitaMedicaSample1() {
        return new CitaMedica()
            .id(1L)
            .codigoCita("codigoCita1")
            .motivoConsulta("motivoConsulta1")
            .observacionCancelacion("observacionCancelacion1")
            .usuarioCreacion("usuarioCreacion1")
            .usuarioActualizacion("usuarioActualizacion1");
    }

    public static CitaMedica getCitaMedicaSample2() {
        return new CitaMedica()
            .id(2L)
            .codigoCita("codigoCita2")
            .motivoConsulta("motivoConsulta2")
            .observacionCancelacion("observacionCancelacion2")
            .usuarioCreacion("usuarioCreacion2")
            .usuarioActualizacion("usuarioActualizacion2");
    }

    public static CitaMedica getCitaMedicaRandomSampleGenerator() {
        return new CitaMedica()
            .id(longCount.incrementAndGet())
            .codigoCita(UUID.randomUUID().toString())
            .motivoConsulta(UUID.randomUUID().toString())
            .observacionCancelacion(UUID.randomUUID().toString())
            .usuarioCreacion(UUID.randomUUID().toString())
            .usuarioActualizacion(UUID.randomUUID().toString());
    }
}
