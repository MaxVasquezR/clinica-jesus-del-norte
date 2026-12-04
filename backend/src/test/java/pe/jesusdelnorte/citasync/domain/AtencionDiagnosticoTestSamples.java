package pe.jesusdelnorte.citasync.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class AtencionDiagnosticoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static AtencionDiagnostico getAtencionDiagnosticoSample1() {
        return new AtencionDiagnostico()
            .id(1L)
            .observacion("observacion1")
            .usuarioCreacion("usuarioCreacion1")
            .usuarioActualizacion("usuarioActualizacion1");
    }

    public static AtencionDiagnostico getAtencionDiagnosticoSample2() {
        return new AtencionDiagnostico()
            .id(2L)
            .observacion("observacion2")
            .usuarioCreacion("usuarioCreacion2")
            .usuarioActualizacion("usuarioActualizacion2");
    }

    public static AtencionDiagnostico getAtencionDiagnosticoRandomSampleGenerator() {
        return new AtencionDiagnostico()
            .id(longCount.incrementAndGet())
            .observacion(UUID.randomUUID().toString())
            .usuarioCreacion(UUID.randomUUID().toString())
            .usuarioActualizacion(UUID.randomUUID().toString());
    }
}
