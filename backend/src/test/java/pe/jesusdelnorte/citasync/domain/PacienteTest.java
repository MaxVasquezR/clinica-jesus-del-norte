package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.AseguradoraTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.PacienteTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.PersonaTestSamples.*;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class PacienteTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Paciente.class);
        Paciente paciente1 = getPacienteSample1();
        Paciente paciente2 = new Paciente();
        assertThat(paciente1).isNotEqualTo(paciente2);

        paciente2.setId(paciente1.getId());
        assertThat(paciente1).isEqualTo(paciente2);

        paciente2 = getPacienteSample2();
        assertThat(paciente1).isNotEqualTo(paciente2);
    }

    @Test
    void personaTest() {
        Paciente paciente = getPacienteRandomSampleGenerator();
        Persona personaBack = getPersonaRandomSampleGenerator();

        paciente.setPersona(personaBack);
        assertThat(paciente.getPersona()).isEqualTo(personaBack);

        paciente.persona(null);
        assertThat(paciente.getPersona()).isNull();
    }

    @Test
    void aseguradoraTest() {
        Paciente paciente = getPacienteRandomSampleGenerator();
        Aseguradora aseguradoraBack = getAseguradoraRandomSampleGenerator();

        paciente.setAseguradora(aseguradoraBack);
        assertThat(paciente.getAseguradora()).isEqualTo(aseguradoraBack);

        paciente.aseguradora(null);
        assertThat(paciente.getAseguradora()).isNull();
    }
}
