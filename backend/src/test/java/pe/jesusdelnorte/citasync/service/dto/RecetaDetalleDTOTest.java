package pe.jesusdelnorte.citasync.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class RecetaDetalleDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(RecetaDetalleDTO.class);
        RecetaDetalleDTO recetaDetalleDTO1 = new RecetaDetalleDTO();
        recetaDetalleDTO1.setId(1L);
        RecetaDetalleDTO recetaDetalleDTO2 = new RecetaDetalleDTO();
        assertThat(recetaDetalleDTO1).isNotEqualTo(recetaDetalleDTO2);
        recetaDetalleDTO2.setId(recetaDetalleDTO1.getId());
        assertThat(recetaDetalleDTO1).isEqualTo(recetaDetalleDTO2);
        recetaDetalleDTO2.setId(2L);
        assertThat(recetaDetalleDTO1).isNotEqualTo(recetaDetalleDTO2);
        recetaDetalleDTO1.setId(null);
        assertThat(recetaDetalleDTO1).isNotEqualTo(recetaDetalleDTO2);
    }
}
