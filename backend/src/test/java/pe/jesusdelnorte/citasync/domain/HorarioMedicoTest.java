package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.HorarioMedicoTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.MedicoTestSamples.*;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class HorarioMedicoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(HorarioMedico.class);
        HorarioMedico horarioMedico1 = getHorarioMedicoSample1();
        HorarioMedico horarioMedico2 = new HorarioMedico();
        assertThat(horarioMedico1).isNotEqualTo(horarioMedico2);

        horarioMedico2.setId(horarioMedico1.getId());
        assertThat(horarioMedico1).isEqualTo(horarioMedico2);

        horarioMedico2 = getHorarioMedicoSample2();
        assertThat(horarioMedico1).isNotEqualTo(horarioMedico2);
    }

    @Test
    void medicoTest() {
        HorarioMedico horarioMedico = getHorarioMedicoRandomSampleGenerator();
        Medico medicoBack = getMedicoRandomSampleGenerator();

        horarioMedico.setMedico(medicoBack);
        assertThat(horarioMedico.getMedico()).isEqualTo(medicoBack);

        horarioMedico.medico(null);
        assertThat(horarioMedico.getMedico()).isNull();
    }
}
