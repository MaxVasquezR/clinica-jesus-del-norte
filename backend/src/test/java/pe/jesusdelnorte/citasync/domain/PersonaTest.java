package pe.jesusdelnorte.citasync.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static pe.jesusdelnorte.citasync.domain.MedicoTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.PacienteTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.PersonaTestSamples.*;
import static pe.jesusdelnorte.citasync.domain.UsuarioTestSamples.*;

import org.junit.jupiter.api.Test;
import pe.jesusdelnorte.citasync.web.rest.TestUtil;

class PersonaTest {

    @Test
    void equalsVerifier() throws Exception {
        TestUtil.equalsVerifier(Persona.class);
        Persona persona1 = getPersonaSample1();
        Persona persona2 = new Persona();
        assertThat(persona1).isNotEqualTo(persona2);

        persona2.setId(persona1.getId());
        assertThat(persona1).isEqualTo(persona2);

        persona2 = getPersonaSample2();
        assertThat(persona1).isNotEqualTo(persona2);
    }

    @Test
    void usuarioTest() {
        Persona persona = getPersonaRandomSampleGenerator();
        Usuario usuarioBack = getUsuarioRandomSampleGenerator();

        persona.setUsuario(usuarioBack);
        assertThat(persona.getUsuario()).isEqualTo(usuarioBack);
        assertThat(usuarioBack.getPersona()).isEqualTo(persona);

        persona.usuario(null);
        assertThat(persona.getUsuario()).isNull();
        assertThat(usuarioBack.getPersona()).isNull();
    }

    @Test
    void pacienteTest() {
        Persona persona = getPersonaRandomSampleGenerator();
        Paciente pacienteBack = getPacienteRandomSampleGenerator();

        persona.setPaciente(pacienteBack);
        assertThat(persona.getPaciente()).isEqualTo(pacienteBack);
        assertThat(pacienteBack.getPersona()).isEqualTo(persona);

        persona.paciente(null);
        assertThat(persona.getPaciente()).isNull();
        assertThat(pacienteBack.getPersona()).isNull();
    }

    @Test
    void medicoTest() {
        Persona persona = getPersonaRandomSampleGenerator();
        Medico medicoBack = getMedicoRandomSampleGenerator();

        persona.setMedico(medicoBack);
        assertThat(persona.getMedico()).isEqualTo(medicoBack);
        assertThat(medicoBack.getPersona()).isEqualTo(persona);

        persona.medico(null);
        assertThat(persona.getMedico()).isNull();
        assertThat(medicoBack.getPersona()).isNull();
    }
}
