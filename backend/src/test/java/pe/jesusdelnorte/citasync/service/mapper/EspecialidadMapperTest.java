package pe.jesusdelnorte.citasync.service.mapper;

import static pe.jesusdelnorte.citasync.domain.EspecialidadAsserts.*;
import static pe.jesusdelnorte.citasync.domain.EspecialidadTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EspecialidadMapperTest {

    private EspecialidadMapper especialidadMapper;

    @BeforeEach
    void setUp() {
        especialidadMapper = new EspecialidadMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getEspecialidadSample1();
        var actual = especialidadMapper.toEntity(especialidadMapper.toDto(expected));
        assertEspecialidadAllPropertiesEquals(expected, actual);
    }
}
