package pe.jesusdelnorte.citasync.service.mapper;

import static pe.jesusdelnorte.citasync.domain.RecetaDetalleAsserts.*;
import static pe.jesusdelnorte.citasync.domain.RecetaDetalleTestSamples.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RecetaDetalleMapperTest {

    private RecetaDetalleMapper recetaDetalleMapper;

    @BeforeEach
    void setUp() {
        recetaDetalleMapper = new RecetaDetalleMapperImpl();
    }

    @Test
    void shouldConvertToDtoAndBack() {
        var expected = getRecetaDetalleSample1();
        var actual = recetaDetalleMapper.toEntity(recetaDetalleMapper.toDto(expected));
        assertRecetaDetalleAllPropertiesEquals(expected, actual);
    }
}
