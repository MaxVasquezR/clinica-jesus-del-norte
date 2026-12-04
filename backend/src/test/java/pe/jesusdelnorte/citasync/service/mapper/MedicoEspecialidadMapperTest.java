package pe.jesusdelnorte.citasync.service.mapper;

import static pe.jesusdelnorte.citasync.domain.MedicoEspecialidadAsserts.*;
import static pe.jesusdelnorte.citasync.domain.MedicoEspecialidadTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MedicoEspecialidadMapperTest {

    private MedicoEspecialidadMapper medicoEspecialidadMapper;

    @BeforeEach
    void setUp() {
        medicoEspecialidadMapper = new MedicoEspecialidadMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getMedicoEspecialidadSample1();
        var actual = medicoEspecialidadMapper.toEntity(medicoEspecialidadMapper.toDto(expected));
        assertMedicoEspecialidadAllPropertiesEquals(expected, actual);
    }
}
