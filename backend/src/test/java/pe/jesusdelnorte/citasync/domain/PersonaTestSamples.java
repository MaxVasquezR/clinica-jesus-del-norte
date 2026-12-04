package pe.jesusdelnorte.citasync.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PersonaTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static Persona getPersonaSample1() {
        return new Persona()
            .id(1L)
            .numeroDocumento("numeroDocumento1")
            .nombres("nombres1")
            .apellidos("apellidos1")
            .telefono("telefono1")
            .email("email1")
            .direccion("direccion1")
            .usuarioCreacion("usuarioCreacion1")
            .usuarioActualizacion("usuarioActualizacion1");
    }

    public static Persona getPersonaSample2() {
        return new Persona()
            .id(2L)
            .numeroDocumento("numeroDocumento2")
            .nombres("nombres2")
            .apellidos("apellidos2")
            .telefono("telefono2")
            .email("email2")
            .direccion("direccion2")
            .usuarioCreacion("usuarioCreacion2")
            .usuarioActualizacion("usuarioActualizacion2");
    }

    public static Persona getPersonaRandomSampleGenerator() {
        return new Persona()
            .id(longCount.incrementAndGet())
            .numeroDocumento(UUID.randomUUID().toString())
            .nombres(UUID.randomUUID().toString())
            .apellidos(UUID.randomUUID().toString())
            .telefono(UUID.randomUUID().toString())
            .email(UUID.randomUUID().toString())
            .direccion(UUID.randomUUID().toString())
            .usuarioCreacion(UUID.randomUUID().toString())
            .usuarioActualizacion(UUID.randomUUID().toString());
    }
}
