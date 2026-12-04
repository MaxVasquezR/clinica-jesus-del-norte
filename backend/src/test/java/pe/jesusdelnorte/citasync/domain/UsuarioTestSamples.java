package pe.jesusdelnorte.citasync.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class UsuarioTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);
    private static final AtomicInteger intCount = new AtomicInteger(random.nextInt() + 2 * Short.MAX_VALUE);

    public static Usuario getUsuarioSample1() {
        return new Usuario()
            .id(1L)
            .username("username1")
            .contrasenaHash("contrasenaHash1")
            .intentosFallidos(1)
            .refreshTokenHash("refreshTokenHash1")
            .usuarioCreacion("usuarioCreacion1")
            .usuarioActualizacion("usuarioActualizacion1");
    }

    public static Usuario getUsuarioSample2() {
        return new Usuario()
            .id(2L)
            .username("username2")
            .contrasenaHash("contrasenaHash2")
            .intentosFallidos(2)
            .refreshTokenHash("refreshTokenHash2")
            .usuarioCreacion("usuarioCreacion2")
            .usuarioActualizacion("usuarioActualizacion2");
    }

    public static Usuario getUsuarioRandomSampleGenerator() {
        return new Usuario()
            .id(longCount.incrementAndGet())
            .username(UUID.randomUUID().toString())
            .contrasenaHash(UUID.randomUUID().toString())
            .intentosFallidos(intCount.incrementAndGet())
            .refreshTokenHash(UUID.randomUUID().toString())
            .usuarioCreacion(UUID.randomUUID().toString())
            .usuarioActualizacion(UUID.randomUUID().toString());
    }
}
