package pe.jesusdelnorte.citasync.service.mapper;

import static pe.jesusdelnorte.citasync.domain.PagoTransaccionAsserts.*;
import static pe.jesusdelnorte.citasync.domain.PagoTransaccionTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PagoTransaccionMapperTest {

    private PagoTransaccionMapper pagoTransaccionMapper;

    @BeforeEach
    void setUp() {
        pagoTransaccionMapper = new PagoTransaccionMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getPagoTransaccionSample1();
        var actual = pagoTransaccionMapper.toEntity(pagoTransaccionMapper.toDto(expected));
        assertPagoTransaccionAllPropertiesEquals(expected, actual);
    }
}
