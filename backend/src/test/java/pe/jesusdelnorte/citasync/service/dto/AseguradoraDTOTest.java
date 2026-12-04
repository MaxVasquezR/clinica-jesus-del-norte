package pe.jesusdelnorte.citasync.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class AseguradoraDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AseguradoraDTO.class);
        AseguradoraDTO aseguradoraDTO1 = new AseguradoraDTO();
        aseguradoraDTO1.setId(1L);
        AseguradoraDTO aseguradoraDTO2 = new AseguradoraDTO();
        assertThat(aseguradoraDTO1).isNotEqualTo(aseguradoraDTO2);
        aseguradoraDTO2.setId(aseguradoraDTO1.getId());
        assertThat(aseguradoraDTO1).isEqualTo(aseguradoraDTO2);
        aseguradoraDTO2.setId(2L);
        assertThat(aseguradoraDTO1).isNotEqualTo(aseguradoraDTO2);
        aseguradoraDTO1.setId(null);
        assertThat(aseguradoraDTO1).isNotEqualTo(aseguradoraDTO2);
    }
}
