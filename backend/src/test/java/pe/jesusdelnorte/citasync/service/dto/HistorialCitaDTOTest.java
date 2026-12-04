package pe.jesusdelnorte.citasync.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class HistorialCitaDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(HistorialCitaDTO.class);
        HistorialCitaDTO historialCitaDTO1 = new HistorialCitaDTO();
        historialCitaDTO1.setId(1L);
        HistorialCitaDTO historialCitaDTO2 = new HistorialCitaDTO();
        assertThat(historialCitaDTO1).isNotEqualTo(historialCitaDTO2);
        historialCitaDTO2.setId(historialCitaDTO1.getId());
        assertThat(historialCitaDTO1).isEqualTo(historialCitaDTO2);
        historialCitaDTO2.setId(2L);
        assertThat(historialCitaDTO1).isNotEqualTo(historialCitaDTO2);
        historialCitaDTO1.setId(null);
        assertThat(historialCitaDTO1).isNotEqualTo(historialCitaDTO2);
    }
}
