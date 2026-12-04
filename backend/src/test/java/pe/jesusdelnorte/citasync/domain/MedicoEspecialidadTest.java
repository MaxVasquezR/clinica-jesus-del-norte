package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.EspecialidadTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.MedicoEspecialidadTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.MedicoTestSamples.*;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class MedicoEspecialidadTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(MedicoEspecialidad.class);
        MedicoEspecialidad medicoEspecialidad1 = getMedicoEspecialidadSample1();
        MedicoEspecialidad medicoEspecialidad2 = new MedicoEspecialidad();
        assertThat(medicoEspecialidad1).isNotEqualTo(medicoEspecialidad2);

        medicoEspecialidad2.setId(medicoEspecialidad1.getId());
        assertThat(medicoEspecialidad1).isEqualTo(medicoEspecialidad2);

        medicoEspecialidad2 = getMedicoEspecialidadSample2();
        assertThat(medicoEspecialidad1).isNotEqualTo(medicoEspecialidad2);
    }

    @Test
    void medicoTest() {
        MedicoEspecialidad medicoEspecialidad = getMedicoEspecialidadRandomSampleGenerator();
        Medico medicoBack = getMedicoRandomSampleGenerator();

        medicoEspecialidad.setMedico(medicoBack);
        assertThat(medicoEspecialidad.getMedico()).isEqualTo(medicoBack);

        medicoEspecialidad.medico(null);
        assertThat(medicoEspecialidad.getMedico()).isNull();
    }

    @Test
    void especialidadTest() {
        MedicoEspecialidad medicoEspecialidad = getMedicoEspecialidadRandomSampleGenerator();
        Especialidad especialidadBack = getEspecialidadRandomSampleGenerator();

        medicoEspecialidad.setEspecialidad(especialidadBack);
        assertThat(medicoEspecialidad.getEspecialidad()).isEqualTo(especialidadBack);

        medicoEspecialidad.especialidad(null);
        assertThat(medicoEspecialidad.getEspecialidad()).isNull();
    }
}
