package pe.jesusdelnorte.citasync.service.mapper;

import static pe.jesusdelnorte.citasync.domain.HorarioMedicoAsserts.*;
import static pe.jesusdelnorte.citasync.domain.HorarioMedicoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HorarioMedicoMapperTest {

    private HorarioMedicoMapper horarioMedicoMapper;

    @BeforeEach
    void setUp() {
        horarioMedicoMapper = new HorarioMedicoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getHorarioMedicoSample1();
        var actual = horarioMedicoMapper.toEntity(horarioMedicoMapper.toDto(expected));
        assertHorarioMedicoAllPropertiesEquals(expected, actual);
    }
}
