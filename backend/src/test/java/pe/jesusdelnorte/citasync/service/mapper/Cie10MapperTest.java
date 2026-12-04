package pe.jesusdelnorte.citasync.service.mapper;

import static pe.jesusdelnorte.citasync.domain.Cie10Asserts.*;
import static pe.jesusdelnorte.citasync.domain.Cie10TestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class Cie10MapperTest {

    private Cie10Mapper cie10Mapper;

    @BeforeEach
    void setUp() {
        cie10Mapper = new Cie10MapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getCie10Sample1();
        var actual = cie10Mapper.toEntity(cie10Mapper.toDto(expected));
        assertCie10AllPropertiesEquals(expected, actual);
    }
}
