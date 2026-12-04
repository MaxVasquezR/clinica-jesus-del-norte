package pe.jesusdelnorte.citasync.service.mapper;

import static pe.jesusdelnorte.citasync.domain.AtencionMedicaAsserts.*;
import static pe.jesusdelnorte.citasync.domain.AtencionMedicaTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AtencionMedicaMapperTest {

    private AtencionMedicaMapper atencionMedicaMapper;

    @BeforeEach
    void setUp() {
        atencionMedicaMapper = new AtencionMedicaMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAtencionMedicaSample1();
        var actual = atencionMedicaMapper.toEntity(atencionMedicaMapper.toDto(expected));
        assertAtencionMedicaAllPropertiesEquals(expected, actual);
    }
}
