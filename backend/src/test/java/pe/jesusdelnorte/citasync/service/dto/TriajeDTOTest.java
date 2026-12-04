package pe.jesusdelnorte.citasync.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class TriajeDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(TriajeDTO.class);
        TriajeDTO triajeDTO1 = new TriajeDTO();
        triajeDTO1.setId(1L);
        TriajeDTO triajeDTO2 = new TriajeDTO();
        assertThat(triajeDTO1).isNotEqualTo(triajeDTO2);
        triajeDTO2.setId(triajeDTO1.getId());
        assertThat(triajeDTO1).isEqualTo(triajeDTO2);
        triajeDTO2.setId(2L);
        assertThat(triajeDTO1).isNotEqualTo(triajeDTO2);
        triajeDTO1.setId(null);
        assertThat(triajeDTO1).isNotEqualTo(triajeDTO2);
    }
}
