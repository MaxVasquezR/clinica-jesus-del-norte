package pe.jesusdelnorte.citasync.service.mapper;

import static pe.jesusdelnorte.citasync.domain.RolAsserts.*;
import static pe.jesusdelnorte.citasync.domain.RolTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RolMapperTest {

    private RolMapper rolMapper;

    @BeforeEach
    void setUp() {
        rolMapper = new RolMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getRolSample1();
        var actual = rolMapper.toEntity(rolMapper.toDto(expected));
        assertRolAllPropertiesEquals(expected, actual);
    }
}
