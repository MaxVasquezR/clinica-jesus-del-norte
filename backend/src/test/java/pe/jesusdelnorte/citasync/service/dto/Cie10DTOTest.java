package pe.jesusdelnorte.citasync.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class Cie10DTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(Cie10DTO.class);
        Cie10DTO cie10DTO1 = new Cie10DTO();
        cie10DTO1.setId(1L);
        Cie10DTO cie10DTO2 = new Cie10DTO();
        assertThat(cie10DTO1).isNotEqualTo(cie10DTO2);
        cie10DTO2.setId(cie10DTO1.getId());
        assertThat(cie10DTO1).isEqualTo(cie10DTO2);
        cie10DTO2.setId(2L);
        assertThat(cie10DTO1).isNotEqualTo(cie10DTO2);
        cie10DTO1.setId(null);
        assertThat(cie10DTO1).isNotEqualTo(cie10DTO2);
    }
}
