package pe.jesusdelnorte.citasync.service.mapper;

import static pe.jesusdelnorte.citasync.domain.AseguradoraAsserts.*;
import static pe.jesusdelnorte.citasync.domain.AseguradoraTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AseguradoraMapperTest {

    private AseguradoraMapper aseguradoraMapper;

    @BeforeEach
    void setUp() {
        aseguradoraMapper = new AseguradoraMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAseguradoraSample1();
        var actual = aseguradoraMapper.toEntity(aseguradoraMapper.toDto(expected));
        assertAseguradoraAllPropertiesEquals(expected, actual);
    }
}
