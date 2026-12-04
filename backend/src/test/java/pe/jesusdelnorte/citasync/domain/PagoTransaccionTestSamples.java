package pe.jesusdelnorte.citasync.domain;

import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

public class PagoTransaccionTestSamples {

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    public static PagoTransaccion getPagoTransaccionSample1() {
        return new PagoTransaccion()
            .id(1L)
            .codigoTransaccion("codigoTransaccion1")
            .numeroOperacion("numeroOperacion1")
            .numeroComprobante("numeroComprobante1")
            .rucCliente("rucCliente1")
            .razonSocialCliente("razonSocialCliente1")
            .motivoAnulacion("motivoAnulacion1")
            .usuarioCreacion("usuarioCreacion1")
            .usuarioActualizacion("usuarioActualizacion1");
    }

    public static PagoTransaccion getPagoTransaccionSample2() {
        return new PagoTransaccion()
            .id(2L)
            .codigoTransaccion("codigoTransaccion2")
            .numeroOperacion("numeroOperacion2")
            .numeroComprobante("numeroComprobante2")
            .rucCliente("rucCliente2")
            .razonSocialCliente("razonSocialCliente2")
            .motivoAnulacion("motivoAnulacion2")
            .usuarioCreacion("usuarioCreacion2")
            .usuarioActualizacion("usuarioActualizacion2");
    }

    public static PagoTransaccion getPagoTransaccionRandomSampleGenerator() {
        return new PagoTransaccion()
            .id(longCount.incrementAndGet())
            .codigoTransaccion(UUID.randomUUID().toString())
            .numeroOperacion(UUID.randomUUID().toString())
            .numeroComprobante(UUID.randomUUID().toString())
            .rucCliente(UUID.randomUUID().toString())
            .razonSocialCliente(UUID.randomUUID().toString())
            .motivoAnulacion(UUID.randomUUID().toString())
            .usuarioCreacion(UUID.randomUUID().toString())
            .usuarioActualizacion(UUID.randomUUID().toString());
    }
}
