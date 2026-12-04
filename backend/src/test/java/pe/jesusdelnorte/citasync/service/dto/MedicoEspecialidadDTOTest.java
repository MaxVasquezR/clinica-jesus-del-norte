package pe.jesusdelnorte.citasync.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class MedicoEspecialidadDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(MedicoEspecialidadDTO.class);
        MedicoEspecialidadDTO medicoEspecialidadDTO1 = new MedicoEspecialidadDTO();
        medicoEspecialidadDTO1.setId(1L);
        MedicoEspecialidadDTO medicoEspecialidadDTO2 = new MedicoEspecialidadDTO();
        assertThat(medicoEspecialidadDTO1).isNotEqualTo(medicoEspecialidadDTO2);
        medicoEspecialidadDTO2.setId(medicoEspecialidadDTO1.getId());
        assertThat(medicoEspecialidadDTO1).isEqualTo(medicoEspecialidadDTO2);
        medicoEspecialidadDTO2.setId(2L);
        assertThat(medicoEspecialidadDTO1).isNotEqualTo(medicoEspecialidadDTO2);
        medicoEspecialidadDTO1.setId(null);
        assertThat(medicoEspecialidadDTO1).isNotEqualTo(medicoEspecialidadDTO2);
    }
}
