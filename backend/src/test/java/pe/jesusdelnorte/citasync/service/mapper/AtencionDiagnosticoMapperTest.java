package pe.jesusdelnorte.citasync.service.mapper;

import static pe.jesusdelnorte.citasync.domain.AtencionDiagnosticoAsserts.*;
import static pe.jesusdelnorte.citasync.domain.AtencionDiagnosticoTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class AtencionDiagnosticoMapperTest {

    private AtencionDiagnosticoMapper atencionDiagnosticoMapper;

    @BeforeEach
    void setUp() {
        atencionDiagnosticoMapper = new AtencionDiagnosticoMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getAtencionDiagnosticoSample1();
        var actual = atencionDiagnosticoMapper.toEntity(atencionDiagnosticoMapper.toDto(expected));
        assertAtencionDiagnosticoAllPropertiesEquals(expected, actual);
    }
}
