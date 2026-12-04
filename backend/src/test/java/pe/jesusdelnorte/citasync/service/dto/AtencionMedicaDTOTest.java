package pe.jesusdelnorte.citasync.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class AtencionMedicaDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(AtencionMedicaDTO.class);
        AtencionMedicaDTO atencionMedicaDTO1 = new AtencionMedicaDTO();
        atencionMedicaDTO1.setId(1L);
        AtencionMedicaDTO atencionMedicaDTO2 = new AtencionMedicaDTO();
        assertThat(atencionMedicaDTO1).isNotEqualTo(atencionMedicaDTO2);
        atencionMedicaDTO2.setId(atencionMedicaDTO1.getId());
        assertThat(atencionMedicaDTO1).isEqualTo(atencionMedicaDTO2);
        atencionMedicaDTO2.setId(2L);
        assertThat(atencionMedicaDTO1).isNotEqualTo(atencionMedicaDTO2);
        atencionMedicaDTO1.setId(null);
        assertThat(atencionMedicaDTO1).isNotEqualTo(atencionMedicaDTO2);
    }
}
