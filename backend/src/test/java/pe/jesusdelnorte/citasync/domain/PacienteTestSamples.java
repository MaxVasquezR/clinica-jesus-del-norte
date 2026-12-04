package pe.jesusdelnorte.citasync.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PacienteTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Paciente getPacienteSample1() {
        return new Paciente()
            .id(1L)
            .codigoPaciente("codigoPaciente1")
            .numeroPoliza("numeroPoliza1")
            .alergias("alergias1")
            .usuarioCreacion("usuarioCreacion1")
            .usuarioActualizacion("usuarioActualizacion1");
    }

    public static Paciente getPacienteSample2() {
        return new Paciente()
            .id(2L)
            .codigoPaciente("codigoPaciente2")
            .numeroPoliza("numeroPoliza2")
            .alergias("alergias2")
            .usuarioCreacion("usuarioCreacion2")
            .usuarioActualizacion("usuarioActualizacion2");
    }

    public static Paciente getPacienteRandomSampleGenerator() {
        return new Paciente()
            .id(longCount.incrementAndGet())
            .codigoPaciente(UUID.randomUUID().toString())
            .numeroPoliza(UUID.randomUUID().toString())
            .alergias(UUID.randomUUID().toString())
            .usuarioCreacion(UUID.randomUUID().toString())
            .usuarioActualizacion(UUID.randomUUID().toString());
    }
}
