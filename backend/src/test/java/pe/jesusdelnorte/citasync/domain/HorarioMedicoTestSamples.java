package pe.jesusdelnorte.citasync.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class HorarioMedicoTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static HorarioMedico getHorarioMedicoSample1() {
        return new HorarioMedico()
            .id(1L)
            .horaInicio("horaInicio1")
            .horaFin("horaFin1")
            .duracionCitaMinutos(1)
            .consultorio("consultorio1")
            .usuarioCreacion("usuarioCreacion1")
            .usuarioActualizacion("usuarioActualizacion1");
    }

    public static HorarioMedico getHorarioMedicoSample2() {
        return new HorarioMedico()
            .id(2L)
            .horaInicio("horaInicio2")
            .horaFin("horaFin2")
            .duracionCitaMinutos(2)
            .consultorio("consultorio2")
            .usuarioCreacion("usuarioCreacion2")
            .usuarioActualizacion("usuarioActualizacion2");
    }

    public static HorarioMedico getHorarioMedicoRandomSampleGenerator() {
        return new HorarioMedico()
            .id(longCount.incrementAndGet())
            .horaInicio(UUID.randomUUID().toString())
            .horaFin(UUID.randomUUID().toString())
            .duracionCitaMinutos(intCount.incrementAndGet())
            .consultorio(UUID.randomUUID().toString())
            .usuarioCreacion(UUID.randomUUID().toString())
            .usuarioActualizacion(UUID.randomUUID().toString());
    }
}
