package pe.jesusdelnorte.citasync.service.mapper;

import static pe.jesusdelnorte.citasync.domain.TriajeAsserts.*;
import static pe.jesusdelnorte.citasync.domain.TriajeTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class TriajeMapperTest {

    private TriajeMapper triajeMapper;

    @BeforeEach
    void setUp() {
        triajeMapper = new TriajeMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getTriajeSample1();
        var actual = triajeMapper.toEntity(triajeMapper.toDto(expected));
        assertTriajeAllPropertiesEquals(expected, actual);
    }
}
