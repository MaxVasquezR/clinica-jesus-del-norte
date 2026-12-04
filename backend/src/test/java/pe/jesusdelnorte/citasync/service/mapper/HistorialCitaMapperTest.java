package pe.jesusdelnorte.citasync.service.mapper;

import static pe.jesusdelnorte.citasync.domain.HistorialCitaAsserts.*;
import static pe.jesusdelnorte.citasync.domain.HistorialCitaTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HistorialCitaMapperTest {

    private HistorialCitaMapper historialCitaMapper;

    @BeforeEach
    void setUp() {
        historialCitaMapper = new HistorialCitaMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getHistorialCitaSample1();
        var actual = historialCitaMapper.toEntity(historialCitaMapper.toDto(expected));
        assertHistorialCitaAllPropertiesEquals(expected, actual);
    }
}
