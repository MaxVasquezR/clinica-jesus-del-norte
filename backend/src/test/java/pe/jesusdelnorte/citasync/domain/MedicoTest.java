package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.HorarioMedicoTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.MedicoEspecialidadTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.MedicoTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.PersonaTestSamples.*;

import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class MedicoTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Medico.class);
        Medico medico1 = getMedicoSample1();
        Medico medico2 = new Medico();
        assertThat(medico1).isNotEqualTo(medico2);

        medico2.setId(medico1.getId());
        assertThat(medico1).isEqualTo(medico2);

        medico2 = getMedicoSample2();
        assertThat(medico1).isNotEqualTo(medico2);
    }

    @Test
    void personaTest() {
        Medico medico = getMedicoRandomSampleGenerator();
        Persona personaBack = getPersonaRandomSampleGenerator();

        medico.setPersona(personaBack);
        assertThat(medico.getPersona()).isEqualTo(personaBack);

        medico.persona(null);
        assertThat(medico.getPersona()).isNull();
    }

    @Test
    void especialidadAsignadaTest() {
        Medico medico = getMedicoRandomSampleGenerator();
        MedicoEspecialidad medicoEspecialidadBack = getMedicoEspecialidadRandomSampleGenerator();

        medico.addEspecialidadAsignada(medicoEspecialidadBack);
        assertThat(medico.getEspecialidadAsignadas()).containsOnly(medicoEspecialidadBack);
        assertThat(medicoEspecialidadBack.getMedico()).isEqualTo(medico);

        medico.removeEspecialidadAsignada(medicoEspecialidadBack);
        assertThat(medico.getEspecialidadAsignadas()).doesNotContain(medicoEspecialidadBack);
        assertThat(medicoEspecialidadBack.getMedico()).isNull();

        medico.especialidadAsignadas(new HashSet<>(Set.of(medicoEspecialidadBack)));
        assertThat(medico.getEspecialidadAsignadas()).containsOnly(medicoEspecialidadBack);
        assertThat(medicoEspecialidadBack.getMedico()).isEqualTo(medico);

        medico.setEspecialidadAsignadas(new HashSet<>());
        assertThat(medico.getEspecialidadAsignadas()).doesNotContain(medicoEspecialidadBack);
        assertThat(medicoEspecialidadBack.getMedico()).isNull();
    }

    @Test
    void horarioTest() {
        Medico medico = getMedicoRandomSampleGenerator();
        HorarioMedico horarioMedicoBack = getHorarioMedicoRandomSampleGenerator();

        medico.addHorario(horarioMedicoBack);
        assertThat(medico.getHorarios()).containsOnly(horarioMedicoBack);
        assertThat(horarioMedicoBack.getMedico()).isEqualTo(medico);

        medico.removeHorario(horarioMedicoBack);
        assertThat(medico.getHorarios()).doesNotContain(horarioMedicoBack);
        assertThat(horarioMedicoBack.getMedico()).isNull();

        medico.horarios(new HashSet<>(Set.of(horarioMedicoBack)));
        assertThat(medico.getHorarios()).containsOnly(horarioMedicoBack);
        assertThat(horarioMedicoBack.getMedico()).isEqualTo(medico);

        medico.setHorarios(new HashSet<>());
        assertThat(medico.getHorarios()).doesNotContain(horarioMedicoBack);
        assertThat(horarioMedicoBack.getMedico()).isNull();
    }
}
