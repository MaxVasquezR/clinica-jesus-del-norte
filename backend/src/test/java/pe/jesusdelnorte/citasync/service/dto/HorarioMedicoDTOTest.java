package pe.jesusdelnorte.citasync.service.dto;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class HorarioMedicoDTOTest {

    @Test
    void dtoEqualsVerifier() throws Exception {
        TestUtil.equalsVerifier(HorarioMedicoDTO.class);
        HorarioMedicoDTO horarioMedicoDTO1 = new HorarioMedicoDTO();
        horarioMedicoDTO1.setId(1L);
        HorarioMedicoDTO horarioMedicoDTO2 = new HorarioMedicoDTO();
        assertThat(horarioMedicoDTO1).isNotEqualTo(horarioMedicoDTO2);
        horarioMedicoDTO2.setId(horarioMedicoDTO1.getId());
        assertThat(horarioMedicoDTO1).isEqualTo(horarioMedicoDTO2);
        horarioMedicoDTO2.setId(2L);
        assertThat(horarioMedicoDTO1).isNotEqualTo(horarioMedicoDTO2);
        horarioMedicoDTO1.setId(null);
        assertThat(horarioMedicoDTO1).isNotEqualTo(horarioMedicoDTO2);
    }
}
